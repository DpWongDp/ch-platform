package com.sn.platform.module.rule.compoents;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.solt.CustomContext;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeSwitchComponent;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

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
    
    @Override
    public String processSwitch() throws Exception {
        // 根据 triggerType 进行组件切换
        CustomContext context = this.getContextBean(CustomContext.class);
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
            return false;
        }
        if (StrUtil.isBlank(context.getId()) || ObjectUtil.isNull(context.getFrequency())) {
            return true;
        }
        String rateLimiterCmpKey = PREFIX + StrUtil.COLON + context.getId();
        // 如果为-1，则不设置频率限制
        long expireSecond = Optional.ofNullable(context.getFrequency()).orElse(-1L);
        if (expireSecond <= 0) {
            return true;
        }
        if (redisTemplate.hasKey(rateLimiterCmpKey)) {
            ending();
            if (log.isDebugEnabled()) {
                log.debug("[TriggerSwitchComponent] rate limit, ctx: [{}]", JSONUtil.toJsonStr(context));
            }
            return false;
        }
        redisTemplate.opsForValue().set(rateLimiterCmpKey, System.currentTimeMillis(), expireSecond, TimeUnit.SECONDS);
        return true;
    }
    
    private void ending() {
        setIsEnd(true);
    }
}
