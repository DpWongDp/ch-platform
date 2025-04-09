package com.sn.platform.module.rule.dal.redis;

/**
 * Rule Redis Key 枚举类
 * @author LLD
 * @date 2025/4/2
 */
public interface RedisKeyConstants {


    /**
     * 规则消息KEY
     */
    String CACHE_PREFIX_RULE_INFO = "RULE_CACHE:REALTIME_MESSAGE:RULE_INFO:";

    /**
     * 产品信息KEY
     */
    String CACHE_PREFIX_PRODUCT = "RULE_CACHE:REALTIME_MESSAGE:PRODUCT:";
}
