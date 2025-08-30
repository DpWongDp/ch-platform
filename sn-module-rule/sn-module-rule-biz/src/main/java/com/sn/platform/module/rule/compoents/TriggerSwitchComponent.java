package com.sn.platform.module.rule.compoents;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.solt.CustomContext;
import com.sn.platform.module.rule.util.RuleRateLimiterUtils;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeSwitchComponent;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.Map;
import java.util.Optional;

/**
 * @author laona
 * @since 2024-10-10
 */
@Slf4j
@LiteflowComponent(value = "triggerSwitchCmp", name = "触发类型切换CMP")
public class TriggerSwitchComponent extends NodeSwitchComponent {

    final String PREFIX = "limiterCmp:ruleInfo";
    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    @Resource
    private RuleRateLimiterUtils ruleRateLimiterUtils;

    JSONConfig jsonConfig = new JSONConfig() {{
        setIgnoreNullValue(true);
    }};

    @Override
    public String processSwitch() throws Exception {
        // 根据 triggerType 进行组件切换
        CustomContext context = this.getContextBean(CustomContext.class);
        Map<String, Object> payload = this.getRequestData();
        String traceId = context.getTraceId(); // 从Context获取TraceId

        String triggerType = context.getTriggerType();
        log.info("[TRACE-{}] [TriggerSwitchComponent] 触发类型切换: ruleId={}, triggerType={}, frequency={}",
                traceId, context.getId(), triggerType, context.getFrequency());

        log.debug("[TRACE-{}] [TriggerSwitchComponent] 消息载荷: {}", traceId, JSONUtil.toJsonStr(payload));

        if (log.isDebugEnabled()) {
            log.debug("[TRACE-{}] [TriggerSwitchComponent] ruleInfo: [{}] switch cmp: [{}]", traceId, context.getId(), triggerType);
        }
        return triggerType;
    }

    @Override
    public boolean isAccess() {
        CustomContext context = this.getContextBean(CustomContext.class);
        String traceId = context.getTraceId();

        log.info("[TRACE-{}] [TriggerSwitchComponent] 检查限流和访问权限", traceId);

        if (ObjectUtil.isNull(context)) {
            log.warn("[TRACE-{}] [TriggerSwitchComponent] 上下文为空，跳过处理", traceId);
            return false;
        }

        if (StrUtil.isBlank(context.getId()) || !ObjectUtil.isNotNull(context.getFrequency())) {
            log.info("[TRACE-{}] [TriggerSwitchComponent] 无限流配置，直接通过", traceId);
            return true;
        }

        long expireSecond = Optional.ofNullable(context.getFrequency()).orElse(-1L);
        if (expireSecond <= 0) {
            log.info("[TRACE-{}] [TriggerSwitchComponent] 频率限制为{}，直接通过", traceId, expireSecond);
            return true;
        }

        String rateLimiterCmpKey = ruleRateLimiterUtils.generateLimitKey(context, this.getRequestData());
        boolean isLimited = Boolean.TRUE.equals(redisTemplate.hasKey(rateLimiterCmpKey));

        log.info("[TRACE-{}] [TriggerSwitchComponent] 限流检查: key={}, isLimited={}, frequency={}秒",
                traceId, rateLimiterCmpKey, isLimited, expireSecond);

        if (isLimited) {
            log.warn("[TRACE-{}] [TriggerSwitchComponent] 触发限流，流程结束", traceId);
            ending();
            return false;
        }

        // **添加最终返回日志**
        log.info("[TRACE-{}] [TriggerSwitchComponent] isAccess检查完成，返回true", traceId);
        return true;
    }


    private void ending() {
        setIsEnd(true);
    }
}
