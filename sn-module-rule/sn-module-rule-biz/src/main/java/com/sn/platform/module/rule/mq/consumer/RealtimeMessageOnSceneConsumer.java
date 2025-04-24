package com.sn.platform.module.rule.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.InputDTO;
import com.sn.platform.module.rule.controller.admin.sceneaction.bo.DeviceActionBO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.DeviceTriggerBO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.bo.TriggerBO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.dal.domain.scene.trigger.SelectorValue;
import com.sn.platform.module.rule.dal.mysql.sceneaction.SceneActionMapper;
import com.sn.platform.module.rule.dal.mysql.scenetrigger.SceneTriggerMapper;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import com.sn.platform.module.rule.enums.RuleConditionTypeEnum;
import com.sn.platform.module.rule.util.QlExpressUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * <h1>物模型上报实时数据消费者</h1>
 *
 * @author laona
 * @since 2025/1/16
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RealtimeMessageOnSceneConsumer implements Consumer<Message<CustomMessage>> {
    /**
     * 缓存 key
     */
    private final String CACHE_PREFIX = "SCENE_CACHE:REALTIME_MESSAGE:";
    // 自定义线程池
    private final ExecutorService executorService = Executors.newFixedThreadPool(6);
    private final long EXPIRED_TIME = 300L;

    private final DeviceApi deviceApi;
    private final RedisUtil redisUtil;
    private final SceneTriggerMapper triggerMapper;
    private final SceneActionMapper actionMapper;
    private final QlExpressUtils qlExpressUtils;
    @Autowired
    @Qualifier("messageSceneProcessorExecutor")
    private Executor messageSceneProcessorExecutor;

    /**
     * 消息处理器
     * <pre> <code>
     * // 消息体：
     * {
     *      "messageId": "122223",
     *      "thingId": "FJ_13D_1F_ZNZM_KGK58_ZM_6",
     *      "messageType": "rule_engine",
     *      "payload": {
     *          "LD": "true"
     *      },
     *      "timestamp": 1737008544696,
     *      "tenantId": 1873561897519247362
     *  } </code>
     *  // // 可以实现流式处理
     *  // messageFlux
     *  //         .bufferTimeout(10, Duration.ofSeconds(10))
     *  //         .subscribe(list -> log.info(JSONUtil.toJsonStr(list)));
     * </pre>
     *
     * @param customMessage the input argument
     */
    @Override
    public void accept(Message<CustomMessage> customMessage) {
        CompletableFuture.runAsync(() -> processMessage(customMessage), messageSceneProcessorExecutor)
                .exceptionally(ex -> {
                    log.error("[RealTimeMessageConsumer] 规则执行异常", ex);
                    return null;
                });
    }

    private void processMessage(Message<CustomMessage> customMessage) {
        try {
            if (ObjectUtil.isNull(customMessage.getPayload()) || ObjectUtil.isNull(customMessage.getPayload().getTenantId())) {
                log.warn("[RealtimeMessageOnSceneConsumer] 非法上报信息 message: [{}]", customMessage.getPayload());
                return;
            }
            // 设置租户
            TenantContextHolder.setIgnore(false);
            TenantContextHolder.setTenantId(customMessage.getPayload().getTenantId());

            CustomMessage message = customMessage.getPayload();
            String thingId = message.getThingId();
            DeviceRespDTO deviceInfo = getDeviceWithCache(thingId);
            if (ObjectUtil.isNull(deviceInfo)) {
                log.warn("[RealtimeMessageOnSceneConsumer] device is null: [{}]", JSONUtil.toJsonStr(customMessage));
                return;
            }
            String messageId = message.getMessageId();
            Map<String, Object> payload = message.getPayload();
            if (CollUtil.isEmpty(payload)) {
                log.warn("[RealtimeMessageOnSceneConsumer] payload is empty: [{}]", JSONUtil.toJsonStr(customMessage));
                return;
            }
            // 匹配规则
            // 物模型生成 {$productId.$deviceId.$modelCode : $realTimeValue}
            Map<String, Object> resultMap = new HashMap<>();
            for (Map.Entry<String, Object> entry : payload.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                resultMap.putIfAbsent(key, value);
            }
            if (CollUtil.isEmpty(resultMap)) {
                log.warn("[RealtimeMessageOnSceneConsumer] resultMap is empty: [{}]", JSONUtil.toJsonStr(customMessage));
                return;
            }
            // 获取当前规则，是否符合
            String productId = deviceInfo.getProductId();
            if (StrUtil.isBlank(productId)) {
                log.warn("[RealtimeMessageOnSceneConsumer] productId is null");
                return;
            }
            List<TriggerBO> allMatchRules = getAllMatchRules(productId);
            if (CollectionUtil.isEmpty(allMatchRules)) {
                log.warn("[RealtimeMessageOnSceneConsumer] 没有生效的规则: productId = [{}]", productId);
                return;
            }
            // 当前上报消息的所有物模型数据的 modelCode 集合
            Set<String> modelCodeSet = resultMap.keySet();
            for (TriggerBO triggerBO : allMatchRules) {
                DeviceTriggerBO deviceTriggerBO = triggerBO.getDevice();
                if (ObjectUtil.isNull(deviceTriggerBO)) {
                    log.warn("[RealtimeMessageOnSceneConsumer] 当前规则配置为空，trigger.device 为空");
                    continue;
                }
                List<SelectorValue> selectorValues = deviceTriggerBO.getSelectorValues();
                if (CollectionUtil.isEmpty(selectorValues)) {
                    log.warn("[RealtimeMessageOnSceneConsumer] 当前规则配置为空，trigger.selectorValues 为空");
                    continue;
                }
                // 获取规则的判断条件： or 还是 and
                SelectorValue selectorValue = selectorValues.get(0);
                // 物模型数据
                Set<String> ruleModelCodeSet = selectorValues.stream()
                        .map(SelectorValue::getKey)
                        .collect(Collectors.toSet());
                // 全部满足才会产生告警
                if (StrUtil.equals(selectorValue.getType(), "and")) {
                    // 判断规则中的元素是否都在当前上报的消息中，如果不是全包含，
                    if (!CollectionUtil.containsAll(ruleModelCodeSet, modelCodeSet)) {
                        log.warn("[RealtimeMessageOnSceneConsumer] 当前规则(and)不匹配，modelCodes: [{}], ruleModelCodes: [{}]",
                                JSONUtil.toJsonStr(modelCodeSet), JSONUtil.toJsonStr(selectorValues));
                        continue;
                    }
                    // 规则匹配
                    boolean allMatch = selectorValues.stream().allMatch(sv -> matchRule(sv, payload));
                    // allMatch == true 就是匹配成功
                    if (!allMatch) {
                        continue;
                    }
                    // 成功生成规则的数据需要进行设备反控(操作 action 里面的数据)
                    // 执行设备反控
                    log.info("[RealtimeMessageOnSceneConsumer] 规则匹配成功，规则：[{}], 消息(id={}): [{}]",
                            JSONUtil.toJsonStr(triggerBO), messageId, JSONUtil.toJsonStr(payload));
                    String triggerId = triggerBO.getId();
                    SceneActionDO actionDO = actionMapper.selectOne(SceneActionDO::getTriggerId, triggerId);
                    if (ObjectUtil.isNull(actionDO)) {
                        continue;
                    }
                    List<DeviceActionBO> deviceActionBOList = JSONUtil.toList(actionDO.getExecutors(), DeviceActionBO.class);
                    // 是否并发
                    Boolean isParallel = BooleanUtil.toBooleanObject(actionDO.getParallel().toString());
                    if (isParallel) {
                        CompletableFuture<?>[] futures = new CompletableFuture[deviceActionBOList.size()];
                        for (int i = 0; i < deviceActionBOList.size(); i++) {
                            DeviceActionBO deviceActionBO = deviceActionBOList.get(i);
                            Map<String, Object> params = deviceActionBO.getMessage();
                            String thirdId = (String) params.get("thingId");
                            String functionId = (String) params.get("functionId");
                            futures[i] = CompletableFuture.runAsync(() -> {
                                DeviceControlReqMessageDTO controlMessage = convertToControlMessage(messageId, thirdId, functionId, params);
                                deviceApi.deviceControlSync(thirdId, controlMessage);
                            }, executorService);
                        }
                        // 等待所有任务完成
                        CompletableFuture.allOf(futures).join();
                        log.info("[RealtimeMessageOnSceneConsumer] 规则匹配成功，已经进行设备反控");
                        continue;
                    } else {
                        deviceActionBOList.forEach(deviceActionBO -> {
                            Map<String, Object> params = deviceActionBO.getMessage();
                            String thirdId = (String) params.get("thingId");
                            String functionId = (String) params.get("functionId");
                            DeviceControlReqMessageDTO controlMessage = convertToControlMessage(messageId, thirdId, functionId, params);
                            deviceApi.deviceControlSync(thirdId, controlMessage);
                        });
                        continue;
                    }
                } else if (StrUtil.equals(selectorValue.getType(), "or")) {
                    // 满足其一就可以，需要逐个判断
                    Set<String> intersectionDistinct = CollUtil.intersectionDistinct(ruleModelCodeSet, modelCodeSet);
                    if (CollUtil.isEmpty(intersectionDistinct)) {
                        log.debug("[RealtimeMessageOnSceneConsumer] 当前规则(or)不匹配，modelCodes: [{}], ruleModelCodes: [{}]",
                                JSONUtil.toJsonStr(modelCodeSet), JSONUtil.toJsonStr(selectorValues));
                        continue;
                    }
                    // 规则匹配
                    boolean anyMatch = selectorValues.stream()
                            .filter(sv -> intersectionDistinct.contains(sv.getKey()))
                            .anyMatch(sv -> matchRule(sv, payload));
                    // anyMatch  == true 就是匹配成功
                    // 添加规则不匹配原因
                    if (!anyMatch) {
                        log.debug("[RealtimeMessageOnSceneConsumer] 规则不匹配，原因：条件不满足。规则值:[{}]，上报值:[{}]",
                                selectorValues.stream().map(SelectorValue::getValue).collect(Collectors.toList()),
                                selectorValues.stream().map(sv -> payload.get(sv.getKey())).collect(Collectors.toList()));
                        continue;
                    }
                    // 成功生成规则的数据需要进行设备反控(操作 action 里面的数据)
                    // 执行设备反控
                    log.debug("[RealtimeMessageOnSceneConsumer] 规则匹配成功，规则：[{}], 消息(id={}): [{}]",
                            JSONUtil.toJsonStr(triggerBO), messageId, JSONUtil.toJsonStr(payload));
                    String triggerId = triggerBO.getId();
                    SceneActionDO actionDO = actionMapper.selectOne(SceneActionDO::getTriggerId, triggerId);
                    if (ObjectUtil.isNull(actionDO)) {
                        continue;
                    }
                    List<DeviceActionBO> deviceActionBOList = JSONUtil.toList(actionDO.getExecutors(), DeviceActionBO.class);
                    // 是否并发
                    Boolean isParallel = BooleanUtil.toBooleanObject(actionDO.getParallel().toString());
                    if (isParallel) {
                        CompletableFuture<?>[] futures = new CompletableFuture[deviceActionBOList.size()];
                        for (int i = 0; i < deviceActionBOList.size(); i++) {
                            DeviceActionBO deviceActionBO = deviceActionBOList.get(i);
                            Map<String, Object> params = deviceActionBO.getMessage();
                            String thirdId = (String) params.get("thingId");
                            String functionId = (String) params.get("functionId");
                            futures[i] = CompletableFuture.runAsync(() -> {
                                DeviceControlReqMessageDTO controlMessage = convertToControlMessage(messageId, thirdId, functionId, params);
                                deviceApi.deviceControlSync(thirdId, controlMessage);
                            }, executorService);
                        }
                        // 等待所有任务完成
                        CompletableFuture.allOf(futures).join();
                        log.info("[RealtimeMessageOnSceneConsumer] 规则匹配成功，已经进行设备反控");
                        continue;
                    } else {
                        deviceActionBOList.forEach(deviceActionBO -> {
                            Map<String, Object> params = deviceActionBO.getMessage();
                            String thirdId = (String) params.get("thingId");
                            String functionId = (String) params.get("functionId");
                            DeviceControlReqMessageDTO controlMessage = convertToControlMessage(messageId, thirdId, functionId, params);
                            deviceApi.deviceControlSync(thirdId, controlMessage);
                        });
                        continue;
                    }
                } else {
                    log.warn("[RealtimeMessageOnSceneConsumer] 当前触发器触发条件配置异常: [{}]", JSONUtil.toJsonStr(selectorValue));
                    continue;
                }
            }
        } catch (Throwable e) {
            log.error("[RealtimeMessageOnSceneConsumer] 消费失败: [{}]", e.getLocalizedMessage(), e);
        }
    }

    @NotNull
    private static DeviceControlReqMessageDTO convertToControlMessage(
            String messageId, String thirdId, String functionId, Map<String, Object> params) {
        DeviceControlReqMessageDTO controlMessage = DeviceControlReqMessageDTO.of();
        controlMessage.setMessageId(messageId);
        controlMessage.setThingId(thirdId);
        controlMessage.setFunctionId(functionId);
        controlMessage.setTimestamp(System.currentTimeMillis());
        List<InputDTO<String, Object>> inputDTOS = new LinkedList<>();
        params.forEach((key, value) -> {
            InputDTO<String, Object> inputDTO = new InputDTO<>();
            inputDTO.setName(key);
            inputDTO.setValue(value);
            inputDTOS.add(inputDTO);
        });
        controlMessage.setPayload(inputDTOS);
        return controlMessage;
    }

    /**
     * 全量规则匹配
     *
     * @param sv      规则中的配置
     * @param payload 实时上报物模型数据
     * @return 满足条件返回 true，不满足返回 false
     */
    private boolean matchRule(SelectorValue sv, Map<String, Object> payload) {
        String modelCode = sv.getKey();
        // 不强制转为String，保留原始类型
        Object realtimeValue = payload.get(modelCode);
        String termType = sv.getTermType();
        Object targetValue = sv.getValue();
        RuleConditionTypeEnum termTypeEnum = RuleConditionTypeEnum.of(termType);

        // 根据不同类型构建表达式
        String expression;
        if (realtimeValue instanceof String) {
            expression = String.format("\"%s\" %s %s", realtimeValue, termTypeEnum.getCondition(), targetValue);
        } else {
            expression = String.format("%s %s %s", realtimeValue, termTypeEnum.getCondition(), targetValue);
        }

        try {
            return (Boolean) qlExpressUtils.execute(expression);
        } catch (Exception e) {
            log.error("[RealtimeMessageOnSceneConsumer] qlExpressUtils execute error, expression:[{}], realtimeValue type:[{}]",
                    expression, realtimeValue != null ? realtimeValue.getClass().getName() : "null", e);
            return false;
        }
    }

    /**
     * 判断当前上报物模型信息是否有符合的规则
     *
     * @param productId 产品ID
     * @return 所有符合规则触发器
     */
    private List<TriggerBO> getAllMatchRules(String productId) {
        String key = CACHE_PREFIX + "TRIGGER:" + productId;
        String cacheValue = (String) redisUtil.get(key);

        // 正确使用StrUtil检查字符串
        List<TriggerBO> triggerDOList = StrUtil.isEmpty(cacheValue) ?
                new ArrayList<>() : JSONUtil.toList(cacheValue, TriggerBO.class);

        if (CollUtil.isEmpty(triggerDOList)) {
            List<SceneTriggerDO> resultList = triggerMapper.selectAllRuleByProductId(productId);
            if (CollectionUtil.isEmpty(resultList)) {
                return List.of();
            }

            // 初始化一个新的非null列表
            triggerDOList = new ArrayList<>();

            for (SceneTriggerDO triggerDO : resultList) {
                // 目前只支持设备触发，暂不支持定时任务触发
                if (!StrUtil.equals(triggerDO.getType(), "device")) {
                    log.debug("[getAllMatchRules] 暂不支持当前类型的触发器: [{}]", JSONUtil.toJsonStr(triggerDO));
                    continue;
                }
                TriggerBO triggerBO = BeanUtil.copyProperties(triggerDO, TriggerBO.class, "device");
                String device = triggerDO.getDevice();
                JSONObject deviceJsonObj = JSONUtil.parseObj(device);
                DeviceTriggerBO deviceTriggerBO = BeanUtil.toBean(deviceJsonObj, DeviceTriggerBO.class);
                triggerBO.setDevice(deviceTriggerBO);
                triggerDOList.add(triggerBO);
            }

            // 写入缓存，避免重复查询
            if (!CollUtil.isEmpty(triggerDOList)) {
                redisUtil.set(key, JSONUtil.toJsonStr(triggerDOList), EXPIRED_TIME);
            }
        }

        return triggerDOList;
    }

    /**
     * 获取设备信息
     *
     * @param thingId thirdId,设备三方ID
     * @return {@link DeviceRespDTO} 设备信息
     */
    public DeviceRespDTO getDeviceWithCache(String thingId) {
        // 当前 rpc 接口已经内置缓冲层，
        return deviceApi.getByThirdId(thingId).getUncheckedData();
    }
}
