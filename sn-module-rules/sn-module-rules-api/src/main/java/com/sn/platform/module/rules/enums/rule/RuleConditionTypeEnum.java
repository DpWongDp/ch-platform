package com.sn.platform.module.rules.enums.rule;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>规则条件类型枚举类</h1>
 * lt （less than）               小于
 * le （less than or equal to）   小于等于
 * eq （equal to）                等于
 * ne （not equal to）            不等于
 * ge （greater than or equal to）大于等于
 * gt （greater than）            大于
 * @author laona
 * @since 2024/1/10
 */
@Getter
@AllArgsConstructor
public enum RuleConditionTypeEnum {
    /**
     * eq （equal to） 等于
     */
    eq("==", "等于"),
    /**
     * lt （less than） 小于
     */
    lt("<", "小于"),
    /**
     * le （less than or equal to） 小于等于
     */
    le("<=", "小于等于"),
    /**
     * ge （greater than or equal to）大于等于
     */
    ge(">=", "大于等于"),
    /**
     * gt （greater than） 大于
     */
    gt(">", "大于"),
    /**
     * 在...之间 between
     */
    btw("btw", "在...之间"),
    /**
     * 不在...之间 not between
     */
    nbtw("nbtw", "在...之间"),
    
    ;
    
    private final String condition;
    private final String describe;
    
    public static RuleConditionTypeEnum of(String condition) {
        for (RuleConditionTypeEnum conditionTypeEnum : values()) {
            if (StrUtil.equals(condition, conditionTypeEnum.getCondition())
                    || StrUtil.equals(condition, conditionTypeEnum.name())) {
                return conditionTypeEnum;
            }
        }
        // 非法表达式
        throw ServiceExceptionUtil.exception(String.format("illegal condition: [%s]", condition));
    }
}
