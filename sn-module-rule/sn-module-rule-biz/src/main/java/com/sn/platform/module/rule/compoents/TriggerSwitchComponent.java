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
        // **添加消息打印**
        log.info("[TriggerSwitchComponent] 处理消息: payload={}, ruleId={}, triggerType={}",
                JSONUtil.toJsonStr(payload), context.getId(), context.getTriggerType());

        String triggerType = context.getTriggerType();
        if (log.isDebugEnabled()) {
            log.debug("[TriggerSwitchComponent] ruleInfo: [{}] switch cmp: [{}]", context.getId(), triggerType);
        }
        return triggerType;
    }
    
    @Override
    public boolean isAccess() {
        // 限流
        CustomContext context = this.getContextBean(CustomContext.class);
        if (ObjectUtil.isNull(context)) {
            log.warn("[TriggerSwitchComponent], context 为空，没有进入节点");
            return false;
        }
        if (StrUtil.isBlank(context.getId()) || !ObjectUtil.isNotNull(context.getFrequency())) {
            return true;
        }
        long expireSecond = Optional.ofNullable(context.getFrequency()).orElse(-1L);
        if (expireSecond <= 0) {
            return true;
        }
        String rateLimiterCmpKey = ruleRateLimiterUtils.generateLimitKey(context,this.getRequestData());
        // 如果为-1，则不设置频率限制
        if (Boolean.TRUE.equals(redisTemplate.hasKey(rateLimiterCmpKey))) {
            log.warn("[TriggerSwitchComponent], 限流， key: [{}]，没有进入节点", rateLimiterCmpKey);
            ending();
            return false;
        }
        return true;
    }
    
    private void ending() {
        setIsEnd(true);
    }
}
