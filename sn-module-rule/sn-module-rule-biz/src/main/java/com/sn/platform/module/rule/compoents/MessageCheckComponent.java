package com.sn.platform.module.rule.compoents;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleDeviceVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 消息检查组件
 * 改进：从Redis拉取设备完整状态，与新消息进行合并，存储到Context中
 *
 * @author laona
 * @since 2024-10-09
 */
@Slf4j
@LiteflowComponent(value = "msgCheckCmp", name = "消息检查CMP")
public class MessageCheckComponent extends NodeComponent {

    private static final String DEVICE_PROPERTY_PREFIX = "device:property:";

    JSONConfig jsonConfig = new JSONConfig() {{
        setIgnoreNullValue(true);
    }};

    @Resource
    private RedisUtil redisUtil;

    @Override
    public void process() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        Map<String, Object> currentPayload = this.getRequestData();

        String traceId = context.getTraceId();
        log.info("[MessageCheckComponent] 开始消息检查: ruleId={}, ruleName={}",
                context.getId(), context.getName());
        log.debug("[MessageCheckComponent] 消息内容: payload={}", JSONUtil.toJsonStr(currentPayload));

        if (ObjectUtil.isNull(context) || ObjectUtil.isNull(context.getDeviceRespDTO())) {
            log.warn("[MessageCheckComponent] 上下文或设备信息为空");
            return;
        }

        String deviceId = context.getDeviceRespDTO().getId();

        // 关键改进：从Redis拉取该设备的历史属性状态
        Map<String, Object> devicePropertyMap = getDevicePropertyFromRedis(deviceId);
        log.info("[MessageCheckComponent] 从Redis获取历史属性: deviceId={}, 历史属性字段数={}",
                deviceId, devicePropertyMap.size());

        // 关键步骤：将新消息与历史状态进行合并（新数据覆盖旧数据）
        Map<String, Object> mergedPayload = mergePayload(devicePropertyMap, currentPayload);
        log.info("[MessageCheckComponent] 消息合并完成: 合并前字段数={}, 当前字段数={}, 合并后字段数={}, 合并内容={}",
                devicePropertyMap.size(), currentPayload.size(), mergedPayload.size(),
                JSONUtil.toJsonStr(mergedPayload));

        // 将合并后的完整数据保存到Context中
        context.setMergedPayload(mergedPayload);
        log.info("[MessageCheckComponent] 已将完整合并数据保存到Context");

        // 将合并后的数据也保存回Redis，供下一条消息到达时使用
        saveDevicePropertyToRedis(deviceId, mergedPayload);
        log.info("[MessageCheckComponent] 设备属性已更新到Redis");

        // 触发条件转换
        List<RuleTriggerVO> ruleTriggerVOS = context.covertTriggerVOList();
        if (CollectionUtil.isEmpty(ruleTriggerVOS)) {
            log.warn("[MessageCheckComponent] 触发条件为空，流程结束: ruleId={}", context.getId());
            ending();
            return;
        }

        log.info("[MessageCheckComponent] 触发条件转换成功: 条件数量={}", ruleTriggerVOS.size());
        for (int i = 0; i < ruleTriggerVOS.size(); i++) {
            RuleTriggerVO trigger = ruleTriggerVOS.get(i);
            log.info("[MessageCheckComponent] 触发条件[{}]: code={}, name={}, type={}, symbol={}, threshold={}",
                    i + 1, trigger.getCode(), trigger.getName(), trigger.getType(),
                    trigger.getSymbol(), trigger.getThreshold());
        }

        context.setTriggerVOList(ruleTriggerVOS);

        // 设备条件转换
        List<RuleDeviceVO> ruleDeviceVOS = context.covertDeviceVOList();
        if (CollectionUtil.isNotEmpty(ruleDeviceVOS)) {
            log.info("[MessageCheckComponent] 设备条件转换成功: 设备条件数量={}", ruleDeviceVOS.size());
            context.setDeviceVOList(ruleDeviceVOS);
        } else {
            log.info("[MessageCheckComponent] 无设备条件限制");
        }

        log.info("[MessageCheckComponent] 消息检查完成，继续流程");
    }

    /**
     * 从Redis拉取设备的完整属性状态
     *
     * @param deviceId 设备ID
     * @return 设备属性Map，若不存在则返回空Map
     */
    private Map<String, Object> getDevicePropertyFromRedis(String deviceId) {
        try {
            String redisKey = DEVICE_PROPERTY_PREFIX + deviceId;

            if (redisUtil.hasKey(redisKey)) {
                String propertyJson = redisUtil.getStr(redisKey);
                if (ObjectUtil.isNotEmpty(propertyJson)) {
                    Map<String, Object> properties = JSONUtil.toBean(propertyJson, Map.class);
                    log.debug("[MessageCheckComponent] 从Redis获取设备属性: key={}, properties字段={}",
                            redisKey, properties.keySet());
                    return properties;
                }
            }

            log.debug("[MessageCheckComponent] Redis中无该设备的历史属性: key={}", redisKey);
            return new HashMap<>();
        } catch (Exception e) {
            log.warn("[MessageCheckComponent] 从Redis获取设备属性异常", e);
            return new HashMap<>();
        }
    }

    /**
     * 将新消息与历史状态进行合并
     * 新数据覆盖旧数据
     *
     * @param historyPayload 历史状态（从Redis获取）
     * @param currentPayload 新消息（当前上报）
     * @return 合并后的完整数据
     */
    private Map<String, Object> mergePayload(Map<String, Object> historyPayload,
                                             Map<String, Object> currentPayload) {
        Map<String, Object> mergedMap = new HashMap<>(historyPayload);

        if (MapUtil.isNotEmpty(currentPayload)) {
            for (Map.Entry<String, Object> entry : currentPayload.entrySet()) {
                mergedMap.put(entry.getKey(), entry.getValue());
                log.debug("[MessageCheckComponent] 合并字段: key={}, value={}",
                        entry.getKey(), entry.getValue());
            }
        }

        return mergedMap;
    }

    /**
     * 将合并后的完整数据保存回Redis
     * 用于下一条消息到达时进行合并
     *
     * @param deviceId 设备ID
     * @param propertyMap 设备属性Map
     */
    private void saveDevicePropertyToRedis(String deviceId, Map<String, Object> propertyMap) {
        try {
            String redisKey = DEVICE_PROPERTY_PREFIX + deviceId;
            String propertyJson = JSONUtil.toJsonStr(propertyMap);

            // 设置过期时间为24小时（可根据实际需求调整）
            redisUtil.set(redisKey, propertyJson, 86400);

            log.debug("[MessageCheckComponent] 设备属性已保存到Redis: key={}, ttl=86400秒", redisKey);
        } catch (Exception e) {
            log.warn("[MessageCheckComponent] 保存设备属性到Redis异常", e);
        }
    }

    private void ending() {
        this.setIsEnd(true);
    }

    @Override
    public boolean isAccess() {
        CustomContext context = this.getContextBean(CustomContext.class);
        String traceId = context.getTraceId();

        log.info("[MessageCheckComponent] 检查访问权限");

        if (ObjectUtil.isNull(context)) {
            log.warn("[MessageCheckComponent] 上下文为空，跳过处理");
            return false;
        }

        Map<String, Object> payload = this.getRequestData();

        if (MapUtil.isEmpty(payload)) {
            log.warn("[MessageCheckComponent] 消息载荷为空，跳过处理");
            return false;
        }

        boolean hasProduct = !ObjectUtils.isEmpty(context.getProductSimpleInfoDTO());
        boolean hasDevice = !ObjectUtils.isEmpty(context.getDeviceRespDTO());
        log.info("[MessageCheckComponent] 访问权限检查: hasProduct={}, hasDevice={}",
                hasProduct, hasDevice);

        return hasProduct && hasDevice;
    }
}
