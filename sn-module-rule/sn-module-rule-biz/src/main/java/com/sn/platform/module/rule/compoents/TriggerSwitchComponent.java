package com.sn.platform.module.rule.compoents;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.solt.CustomContext;
import com.sn.platform.module.rule.util.RuleRateLimiterUtils;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeSwitchComponent;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 触发类型切换组件
 * 根据触发类型动态选择匹配策略（全匹配或任意匹配）
 * 关键改进：修复isCancelMessage()逻辑，正确检测消警消息
 *
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
@LiteflowComponent(value = "triggerSwitchCmp", name = "触发类型切换CMP")
public class TriggerSwitchComponent extends NodeSwitchComponent {

    final String PREFIX = "limiterCmp:ruleInfo";

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private RuleRateLimiterUtils ruleRateLimiterUtils;

    JSONConfig jsonConfig = new JSONConfig() {{
        setIgnoreNullValue(true);
    }};

    @Override
    public String processSwitch() throws Exception {
        CustomContext context = this.getContextBean(CustomContext.class);
        String triggerType = context.getTriggerType();

        log.info("[TriggerSwitchComponent] 触发类型切换: ruleId={}, triggerType={}, frequency={}",
                context.getId(), triggerType, context.getFrequency());

        return triggerType;
    }

    @Override
    public boolean isAccess() {
        CustomContext context = this.getContextBean(CustomContext.class);

        log.info("[TriggerSwitchComponent] 检查限流和访问权限");

        if (ObjectUtil.isNull(context)) {
            log.warn("[TriggerSwitchComponent] 上下文为空，跳过处理");
            return false;
        }

        if (StrUtil.isBlank(context.getId()) || !ObjectUtil.isNotNull(context.getFrequency())) {
            log.info("[TriggerSwitchComponent] 无限流配置，直接通过");
            return true;
        }

        long expireSecond = Optional.ofNullable(context.getFrequency()).orElse(-1L);
        if (expireSecond <= 0) {
            log.info("[TriggerSwitchComponent] 频率限制为{}，直接通过", expireSecond);
            return true;
        }

        // 关键改进：检查是否为消警消息
        // 消警消息应该绕过限流检查以保证及时消警
        if (isCancelMessage(context)) {
            log.info("[TriggerSwitchComponent] 检测到消警消息，绕过限流检查以保证消警处理");
            return true;
        }

        String rateLimiterCmpKey = ruleRateLimiterUtils.generateLimitKey(context, this.getRequestData());
        boolean isLimited = Boolean.TRUE.equals(redisTemplate.hasKey(rateLimiterCmpKey));

        log.info("[TriggerSwitchComponent] 限流检查: key={}, isLimited={}, frequency={}秒",
                rateLimiterCmpKey, isLimited, expireSecond);

        if (isLimited) {
            log.warn("[TriggerSwitchComponent] 触发限流，流程结束");
            ending();
            return false;
        }

        log.info("[TriggerSwitchComponent] isAccess检查完成，返回true");
        return true;
    }

    /**
     * 判断是否为消警消息
     * 改进逻辑：检查是否有触发条件不满足
     *
     * 判断规则：
     * 1. 获取Context中的合并数据（包含所有字段）
     * 2. 遍历所有触发条件
     * 3. 如果任何触发条件不满足 → 消警信号 → 返回true
     * 4. 如果所有触发条件都满足 → 告警信号 → 返回false
     *
     * @return true 表示是消警消息，应绕过限流
     */
    private boolean isCancelMessage(CustomContext context) {
        try {
            // 获取合并后的完整设备数据
            Map<String, Object> payload = context.getMergedPayload();

            if (MapUtil.isEmpty(payload)) {
                log.debug("[TriggerSwitchComponent] payload为空，不是消警消息");
                return false;
            }

            // 获取所有触发条件
            List<RuleTriggerVO> triggerVOList = context.getTriggerVOList();

            if (triggerVOList == null || triggerVOList.isEmpty()) {
                log.debug("[TriggerSwitchComponent] 触发条件列表为空，无法判断消警");
                return false;
            }

            // 关键逻辑：检查是否有条件不满足
            for (RuleTriggerVO trigger : triggerVOList) {
                String code = trigger.getCode();
                Object value = payload.get(code);

                // 如果字段缺失 → 条件不满足 → 消警信号
                if (value == null) {
                    log.debug("[TriggerSwitchComponent] 消警判定: 字段缺失 code={}", code);
                    return true;
                }

                // 检查该条件是否满足
                boolean isMatch = checkTriggerMatch(trigger, value);

                // 如果任何条件不满足 → 消警信号
                if (!isMatch) {
                    log.debug("[TriggerSwitchComponent] 消警判定: 条件不满足 code={}, value={}, threshold={}",
                            code, value, trigger.getThreshold());
                    return true;
                }
            }

            // 所有条件都满足 → 不是消警消息
            log.debug("[TriggerSwitchComponent] 非消警判定: 所有条件都满足");
            return false;
        } catch (Exception e) {
            log.warn("[TriggerSwitchComponent] 判断消警消息异常", e);
            return false;
        }
    }

    /**
     * 检查单个触发条件是否匹配
     *
     * @param trigger 触发条件
     * @param value   实际值
     * @return true 表示匹配
     */
    private boolean checkTriggerMatch(RuleTriggerVO trigger, Object value) {
        try {
            String targetStr = convertToString(value);
            String thresholdStr = convertToString(trigger.getThreshold());
            String symbol = trigger.getSymbol();

            // 调用overThresholds方法进行比较
            return com.sn.platform.module.rule.util.ExpressUtils.overThresholds(
                    targetStr, thresholdStr, symbol);
        } catch (Exception e) {
            log.warn("[TriggerSwitchComponent] 检查触发条件异常: code={}, value={}",
                    trigger.getCode(), value, e);
            return false;
        }
    }

    /**
     * 将Object转换为String
     *
     * @param obj 需要转换的对象
     * @return String表示
     */
    private String convertToString(Object obj) {
        if (obj == null) {
            return "";
        }

        // Boolean类型：转换为 "1"/"0"
        if (obj instanceof Boolean) {
            return ((Boolean) obj) ? "1" : "0";
        }

        return obj.toString();
    }

    private void ending() {
        setIsEnd(true);
    }
}