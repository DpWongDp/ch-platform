package com.sn.platform.module.rule.service.qlexpress;

import com.ql.util.express.Operator;
import com.sn.platform.module.rule.enums.RuleConditionTypeEnum;

import static cn.hutool.core.util.NumberUtil.parseNumber;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <h1>ge 大于等于处理器</h1>
 * target ge 10 ==>> target >= 10
 * @author laona
 * @since 2024-07-26
 */
@SuppressWarnings("Duplicates")
public class GeOperator extends Operator {
    
    public static final String condition = RuleConditionTypeEnum.ge.getCondition();
    
    @Override
    public Object executeInner(Object[] list) throws Exception {
        if (list == null || list.length != 2) {
            throw exception("ge operation requires two arguments.");
        }
        Number value = parseNumber((String) list[0]);
        Number target = parseNumber((String) list[1]);
        
        return value.doubleValue() >= target.doubleValue();
    }
}
