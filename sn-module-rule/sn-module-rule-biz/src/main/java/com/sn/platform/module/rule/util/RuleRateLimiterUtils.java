package com.sn.platform.module.rule.util;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import com.sn.platform.module.rule.solt.CustomContext;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Component
public class RuleRateLimiterUtils {
    final String PREFIX = "limiterCmp:ruleInfo";
    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    /**
     * 生成限流Key
     * */
    public String generateLimitKey(CustomContext context,Map<String,Object> payload){
        DeviceRespDTO deviceRespDTO = context.getDeviceRespDTO();
        String deviceId = deviceRespDTO.getId();
        StringBuilder sb = new StringBuilder();
        sb.append(PREFIX);
        sb.append(StrUtil.COLON);
        sb.append(context.getId());
        sb.append(StrUtil.COLON);
        sb.append(deviceId);
//        payload.entrySet().stream().forEachOrdered(d->{
//            sb.append(StrUtil.COLON);
//            sb.append(d.getKey());
//            sb.append(StrUtil.COLON);
//            sb.append(d.getValue());
//        });
        return sb.toString();
    }

    public void ruleRateLimit(CustomContext context,Map<String,Object> payload){
        long expireSecond = Optional.ofNullable(context.getFrequency()).orElse(-1L);
        if (expireSecond <= 0) {
            return;
        }
        // 进行限流
        redisTemplate.opsForValue().set(generateLimitKey(context,payload), 1, expireSecond, TimeUnit.SECONDS);
    }
}
