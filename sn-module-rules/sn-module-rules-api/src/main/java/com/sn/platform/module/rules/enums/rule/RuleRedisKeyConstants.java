package com.sn.platform.module.rules.enums.rule;

/**
 * <h1>规则模块 Redis key 常量</h1>
 * @author laona
 * @since 2024/4/8
 */
public interface RuleRedisKeyConstants {
    
    /**
     * 规则列表前缀
     */
    String RULES_RULE_LIST_PREFIX = "RULES:RunningRules";
    
    /**
     * liteflow 上下文名称 key
     */
    String RULES_LITEFLOW_CONTEXT_KEY = "rulesConfigDetailContext";
}
