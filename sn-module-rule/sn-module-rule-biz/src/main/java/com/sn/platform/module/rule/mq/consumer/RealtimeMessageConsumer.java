package com.sn.platform.module.rule.mq.consumer;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoRespVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.dal.redis.RedisKeyConstants;
import com.sn.platform.module.rule.domain.message.CustomMessage;
import com.sn.platform.module.rule.service.ruleinfo.RuleInfoService;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.core.FlowExecutor;
import com.yomahub.liteflow.flow.LiteflowResponse;
import jakarta.annotation.Resource;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * <h1>资产实时消息消费者</h1>
 *
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
@Component
public class RealtimeMessageConsumer implements Consumer<Message<CustomMessage>> {

    @Resource
    private FlowExecutor flowExecutor;
    @Resource
    private DeviceApi deviceApi;
    @Resource
    private RuleInfoService ruleInfoService;
    @Resource
    private RedisUtil redisUtil;
    @Autowired
    @Qualifier("messageProcessorPool")
    private Executor messageProcessorExecutor;

    @Override
    public void accept(Message<CustomMessage> customMessage) {
        CustomMessage message = customMessage.getPayload();
        String traceId = IdUtil.fastSimpleUUID(); // 主 traceId

        // **添加消息接收日志**
        log.info("[TRACE-{}] [RealtimeMessageConsumer] 接收消息: thingId={}, tenantId={}, timestamp={}, messageId={}, payload={}",
                traceId, message.getThingId(), message.getTenantId(), message.getTimestamp(),
                message.getMessageId(), JSONUtil.toJsonStr(message));

        CompletableFuture.runAsync(() -> processMessage(customMessage, traceId), messageProcessorExecutor)
                .exceptionally(ex -> {
                    log.error("[TRACE-{}] [RealtimeMessageConsumer] 规则执行异常: thingId={}", traceId, message.getThingId(), ex);
                    return null;
                });
    }

    private void processMessage(Message<CustomMessage> customMessage, String traceId) {
        try {
            CustomMessage message = customMessage.getPayload();
            log.debug("[TRACE-{}] [RealtimeMessageConsumer] receive message: {}, msgTime: [{}]", traceId, message,
                    LocalDateTimeUtil.format(LocalDateTimeUtil.of(message.getTimestamp()),
                            FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND));

            // **消息验证日志**
            if (!message.validate()) {
                log.warn("[TRACE-{}] [RealtimeMessageConsumer] 消息验证失败: {}", traceId, JSONUtil.toJsonStr(message));
                return;
            }

            if (ObjectUtil.isNull(message.getTenantId())) {
                log.warn("[TRACE-{}] [RealtimeMessageConsumer] 租户ID为空: {}", traceId, JSONUtil.toJsonStr(message));
                return;
            }

            log.info("[TRACE-{}] [RealtimeMessageConsumer] 开始处理租户消息: tenantId={}", traceId, message.getTenantId());

            TenantUtils.execute(message.getTenantId(), () -> {
                // **设备信息获取**
                String thingId = message.getThingId();
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 获取设备信息: thingId={}", traceId, thingId);
                DeviceRespDTO deviceInfo = getDevice(thingId, traceId);
                if (ObjectUtil.isNull(deviceInfo)) {
                    log.warn("[TRACE-{}] [RealtimeMessageConsumer] 设备不存在，处理终止: thingId={}", traceId, thingId);
                    return;
                }
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 设备信息获取成功: deviceId={}, deviceCode={}, productId={}, deviceName={}",
                        traceId, deviceInfo.getId(), deviceInfo.getDeviceCode(), deviceInfo.getProductId(), deviceInfo.getDeviceName());

                // **产品信息获取**
                String productId = deviceInfo.getProductId();
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 获取产品信息: productId={}", traceId, productId);
                ProductSimpleInfoDTO productInfo = this.getProductInfo(productId, traceId);
                if (ObjectUtil.isNull(productInfo)) {
                    log.warn("[TRACE-{}] [RealtimeMessageConsumer] 产品不存在，处理终止: thingId={}, productId={}", traceId, thingId, productId);
                    return;
                }
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 产品信息获取成功: productName={}", traceId, productInfo.getProductName());

                // **规则获取**
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 获取生效规则: productId={}, thingId={}", traceId, productInfo.getId(), thingId);
                List<RuleInfoRespVO> ruleInfoList = getRuleInfoList(productInfo.getId(), thingId, traceId);
                if (CollectionUtil.isEmpty(ruleInfoList)) {
                    log.warn("[TRACE-{}] [RealtimeMessageConsumer] 没有生效的规则，处理终止: thingId={}, productId={}", traceId, thingId, productId);
                    return;
                }

                log.info("[TRACE-{}] [RealtimeMessageConsumer] 找到{}条生效规则，开始逐一处理", traceId, ruleInfoList.size());

                // **规则执行 - 关键修改：通过Context传递TraceId**
                for (int i = 0; i < ruleInfoList.size(); i++) {
                    RuleInfoRespVO info = ruleInfoList.get(i);

                    // 生成子TraceId
                    String ruleTraceId = traceId + "_RULE_" + info.getId() + "_" + (i + 1);

                    log.info("[TRACE-{}] [RealtimeMessageConsumer] 开始执行规则[{}/{}]: ruleId={}, ruleName={}, triggerType={}, frequency={}",
                            ruleTraceId, i + 1, ruleInfoList.size(), info.getId(), info.getName(), info.getTriggerType(), info.getFrequency());

                    // **添加规则详细信息日志**
                    log.info("[TRACE-{}] [RealtimeMessageConsumer] 规则详细信息: autoCancel={}, alarmType={}, levelId={}",
                            ruleTraceId, info.getAutoCancel(), info.getAlarmType(), info.getLevelId());

                    CustomContext customContext = BeanUtil.copyProperties(info, CustomContext.class);
                    customContext.setDeviceRespDTO(deviceInfo);
                    customContext.setProductSimpleInfoDTO(productInfo);
                    customContext.setNoticeLevelId(info.getLevelId());

                    // **关键修改：通过Context传递TraceId**
                    customContext.setTraceId(ruleTraceId);

                    try {
                        log.info("[TRACE-{}] [RealtimeMessageConsumer] 准备执行LiteFlow链路: chainName=ruleEngineChain", ruleTraceId);

                        LiteflowResponse response = flowExecutor.execute2RespWithRid(
                                "ruleEngineChain", message.getPayload(), ruleTraceId, customContext);

                        log.info("[TRACE-{}] [RealtimeMessageConsumer] 规则执行完成: chainId={}, success={}, message={}, executeTime={}ms",
                                ruleTraceId, response.getChainId(), response.isSuccess(), response.getMessage(), response.getExecuteStepStrWithTime());

                        if (!response.isSuccess()) {
                            log.error("[TRACE-{}] [RealtimeMessageConsumer] 规则执行失败: cause={}, executeSteps={}",
                                    ruleTraceId, response.getCause(), response.getExecuteStepStr());
                        }
                    } catch (Exception e) {
                        log.error("[TRACE-{}] [RealtimeMessageConsumer] 规则执行异常: ruleId={}", ruleTraceId, info.getId(), e);
                    }
                }

                log.info("[TRACE-{}] [RealtimeMessageConsumer] 所有规则处理完成", traceId);
            });
        } catch (Throwable e) {
            log.error("[TRACE-{}] [RealtimeMessageConsumer] 消息处理异常", traceId, e);
        }
    }

    /**
     * 获取生效的规则
     */
    private List<RuleInfoRespVO> getRuleInfoList(String productId, String thingId, String traceId) {
        String redisKey = RedisKeyConstants.CACHE_PREFIX_RULE_INFO + thingId;

        log.debug("[TRACE-{}] [RealtimeMessageConsumer] 检查规则缓存: key={}", traceId, redisKey);
        if (redisUtil.hasKey(redisKey)) {
            List<RuleInfoRespVO> resultList = JSONUtil.toList(redisUtil.getStr(redisKey), RuleInfoRespVO.class);
            if (CollectionUtil.isNotEmpty(resultList)) {
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 从缓存获取到{}条规则", traceId, resultList.size());
                return resultList;
            }
        }

        log.info("[TRACE-{}] [RealtimeMessageConsumer] 从数据库查询规则: productId={}, thingId={}", traceId, productId, thingId);
        List<RuleInfoDO> legalRuleInfoList = ruleInfoService.getLegalRuleInfoList(productId, thingId);
        if (CollectionUtil.isEmpty(legalRuleInfoList)) {
            log.info("[TRACE-{}] [RealtimeMessageConsumer] 数据库查询结果为空", traceId);
            return List.of();
        }

        List<RuleInfoRespVO> data = legalRuleInfoList.stream()
                .map(info -> BeanUtil.copyProperties(info, RuleInfoRespVO.class))
                .collect(Collectors.toList());

        int expireTime = 180 + RandomUtil.randomInt(60);
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), expireTime);
        log.info("[TRACE-{}] [RealtimeMessageConsumer] 规则缓存更新: 规则数量={}, 缓存时间={}秒", traceId, data.size(), expireTime);

        return data;
    }

    /**
     * 通过产品ID获取产品信息
     */
    private ProductSimpleInfoDTO getProductInfo(String productId, String traceId) {
        String redisKey = RedisKeyConstants.CACHE_PREFIX_PRODUCT + productId;

        log.debug("[TRACE-{}] [RealtimeMessageConsumer] 检查产品缓存: key={}", traceId, redisKey);
        if (redisUtil.hasKey(redisKey)) {
            ProductSimpleInfoDTO result = JSONUtil.toBean(redisUtil.getStr(redisKey), ProductSimpleInfoDTO.class);
            if (ObjectUtil.isNotNull(result) && StrUtil.isNotBlank(result.getId())) {
                log.info("[TRACE-{}] [RealtimeMessageConsumer] 从缓存获取产品信息成功", traceId);
                return result;
            }
        }

        log.info("[TRACE-{}] [RealtimeMessageConsumer] 调用产品API: productId={}", traceId, productId);
        ProductSimpleInfoDTO data = deviceApi.getProductInfo(productId).getUncheckedData();
        if (ObjectUtil.isEmpty(data)) {
            log.warn("[TRACE-{}] [RealtimeMessageConsumer] 产品API返回空数据", traceId);
            return null;
        }

        int expireTime = 180 + RandomUtil.randomInt(60);
        redisUtil.set(redisKey, JSONUtil.toJsonStr(data), expireTime);
        log.info("[TRACE-{}] [RealtimeMessageConsumer] 产品缓存更新: 缓存时间={}秒", traceId, expireTime);

        return data;
    }

    /**
     * 通过设备编号获取设备信息
     */
    private DeviceRespDTO getDevice(@NonNull String thingId, String traceId) {
        log.info("[TRACE-{}] [RealtimeMessageConsumer] 调用设备API: thingId={}", traceId, thingId);
        CommonResult<DeviceRespDTO> byThirdId = deviceApi.getByThirdId(thingId);
        log.info("[TRACE-{}] [RealtimeMessageConsumer] 设备API响应: {}", traceId, JSONUtil.toJsonStr(byThirdId));

        DeviceRespDTO data = Optional.ofNullable(byThirdId)
                .filter(result -> {
                    boolean success = result.isSuccess();
                    log.debug("[TRACE-{}] [RealtimeMessageConsumer] 设备API调用成功: {}", traceId, success);
                    return success;
                })
                .map(CommonResult::getData)
                .orElse(null);

        if (ObjectUtil.isEmpty(data)) {
            log.warn("[TRACE-{}] [RealtimeMessageConsumer] 获取设备信息失败: response={}", traceId, JSONUtil.toJsonStr(byThirdId));
            return null;
        }

        return data;
    }

    // 兼容旧版本方法
    private List<RuleInfoRespVO> getRuleInfoList(String productId, String thingId) {
        return getRuleInfoList(productId, thingId, "LEGACY");
    }

    private ProductSimpleInfoDTO getProductInfo(String productId) {
        return getProductInfo(productId, "LEGACY");
    }

    private DeviceRespDTO getDevice(@NonNull String thingId) {
        return getDevice(thingId, "LEGACY");
    }
}
