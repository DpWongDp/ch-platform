package com.sn.platform.module.security.utils;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.support.atomic.RedisAtomicLong;
import org.springframework.stereotype.Component;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;

/**
 * <h1>ID 生成工具类</h1>
 * @author laona
 * @since 2024/3/26
 */
@Slf4j
@Component
public class IdGenerateUtil {
    
    final String VISITOR_KEY = "IdGenerator:visitor:counter";
    final static String VISITOR_CODE_PREFIX = "FKYY";
    final static String ALARM_CODE_PREFIX = "GJGD";
    // 日期格式化 yyyyMMddHHmmss
    private static final Function<LocalDateTime, String> getCurrentDateTime = ldt -> ldt.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    
    @Resource
    private RedisTemplate<String, Long> redisTemplate;
    
    /**
     * 生成访客规则 code
     * @return FKYY
     */
    public static String generateVisitorCode() {
        int mills = LocalDateTime.now().getNano() / 1000_000;
        String nowStr = getCurrentDateTime.apply(LocalDateTime.now());
        return VISITOR_CODE_PREFIX + nowStr + mills;
    }

    /**
     * 生成告警工单 code
     * @return GJGD
     */
    public static String generateAlarmCode() {
        int mills = LocalDateTime.now().getNano() / 1000_000;
        String nowStr = getCurrentDateTime.apply(LocalDateTime.now());
        return ALARM_CODE_PREFIX + nowStr + mills;
    }
    
    /**
     * 获取下一个规则参数的编码
     * <pre class="code">
     *     FKYY + 8位数值
     * </pre>
     * @return 编码，如: FKYY00002223
     */
    public String nextRuleCode() {
        Long delta = increase(VISITOR_KEY);
        DecimalFormat decimalFormat = new DecimalFormat("#00000000");
        return VISITOR_CODE_PREFIX + decimalFormat.format(delta);
    }
    
    /**
     * 获取下一个 ID
     * @param key redis#key
     * @return 长整数
     */
    private Long increase(String key) {
        RedisAtomicLong atomicLong = new RedisAtomicLong(key, redisTemplate.getRequiredConnectionFactory());
        return atomicLong.incrementAndGet();
    }
    
}
