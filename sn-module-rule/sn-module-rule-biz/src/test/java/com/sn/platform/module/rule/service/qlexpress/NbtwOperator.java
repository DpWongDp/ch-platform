package com.sn.platform.module.rule.service.qlexpress;

import com.ql.util.express.Operator;
import com.sn.platform.module.rule.enums.RuleConditionTypeEnum;

import static cn.hutool.core.util.NumberUtil.parseNumber;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <h1>nbtw 不在...之间处理器</h1>
 * target nbtw 10,20 ==>> target < 20 || target > 10
 * @author laona
 * @since 2024-07-26
 */
@SuppressWarnings("Duplicates")
public class NbtwOperator extends Operator {
    
    public static final String condition = RuleConditionTypeEnum.nbtw.getCondition();
    
    @Override
    public Object executeInner(Object[] list) throws Exception {
        if (list == null || list.length != 3) {
            throw exception("nbtw operation requires three arguments.");
        }
        Number value = parseNumber((String) list[0]);
        Number lower = parseNumber((String) list[1]);
        Number upper = parseNumber((String) list[2]);
        
        return value.doubleValue() < lower.doubleValue() || value.doubleValue() > upper.doubleValue();
    }
}
