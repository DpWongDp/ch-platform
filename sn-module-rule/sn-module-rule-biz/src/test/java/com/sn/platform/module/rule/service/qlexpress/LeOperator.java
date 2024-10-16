package com.sn.platform.module.rule.service.qlexpress;

import com.ql.util.express.Operator;
import com.sn.platform.module.rule.enums.RuleConditionTypeEnum;

import static cn.hutool.core.util.NumberUtil.parseNumber;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <h1>le 小于等于处理器</h1>
 * target le 10 ==>> target <= 10
 * @author laona
 * @since 2024-07-26
 */
@SuppressWarnings("Duplicates")
public class LeOperator extends Operator {
    
    public static final String condition = RuleConditionTypeEnum.le.getCondition();
    
    @Override
    public Object executeInner(Object[] list) throws Exception {
        if (list == null || list.length != 2) {
            throw exception("le operation requires two arguments.");
        }
        Number value = parseNumber((String) list[0]);
        Number target = parseNumber((String) list[1]);
        
        return value.doubleValue() <= target.doubleValue();
    }
}
