package com.sn.platform.module.rules.dal.redis;

/**
 * <h1>Rules Redis Key 枚举类</h1>
 * @author laona
 * @since 2024/1/11
 */
public interface RedisKeyConstants {
    
    /**
     * 所有启动规则列表
     * KEY 格式：rule_list:{id} VALUE 数据
     */
    String RULES_RULE_LIST_BY_ID = "rule_list:id";
    
    /**
     * 所有启动规则列表
     * KEY 格式：rule_list:{code} VALUE 数据
     */
    String RULES_RULE_LIST_BY_CODE = "rule_list:device_code";
}
