package com.sn.platform.module.rules.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.support.atomic.RedisAtomicLong;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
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
    
    final String RULES_KEY = "IdGenerator:rules:counter";
    final static String RULE_CODE_PREFIX = "GZGJ";
    // 日期格式化 yyyyMMddHHmmss
    private static final Function<LocalDateTime, String> getCurrentDateTime = ldt -> ldt.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
    
    @Resource
    private RedisTemplate<String, Long> redisTemplate;
    
    /**
     * 生成告警规则 code
     * @return GZGJ
     */
    public static String generateRuleCode() {
        int mills = LocalDateTime.now().getNano() / 1000_000;
        String nowStr = getCurrentDateTime.apply(LocalDateTime.now());
        return RULE_CODE_PREFIX + nowStr + mills;
    }
    
    /**
     * 获取下一个规则参数的编码
     * <pre class="code">
     *     GJGZ + 8位数值
     * </pre>
     * @return 编码，如: GJGZ00002223
     */
    public String nextRuleCode() {
        String prefix = "GJGZ";
        Long delta = increase(RULES_KEY);
        DecimalFormat decimalFormat = new DecimalFormat("#00000000");
        return prefix + decimalFormat.format(delta);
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
