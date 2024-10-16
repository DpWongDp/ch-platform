package com.sn.platform.module.rule.service.qlexpress;

import cn.hutool.json.JSONUtil;
import com.ql.util.express.Operator;
import com.sn.platform.module.rule.enums.RuleConditionTypeEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * <h1>btw 在...之间处理器</h1>
 * target btw 10,20 => target >= 20 && target <= 10
 * @author laona
 * @since 2024-07-26
 */
@Slf4j
@SuppressWarnings("Duplicates")
public class BtwOperator extends Operator {
    
    public static final String condition = RuleConditionTypeEnum.btw.getCondition();
    
    @Override
    public Object executeInner(Object[] list) throws Exception {
        // if (list == null || list.length < 3) {
        //     throw exception("btw operation requires three arguments.");
        // }
        log.info("btw 在...之间处理器: [{}]", JSONUtil.toJsonStr(list));
        // Number value = parseNumber((String) list[0]);
        // Number lower = parseNumber((String) list[1]);
        // Number upper = parseNumber((String) list[2]);
        
        // return value.doubleValue() >= lower.doubleValue() && value.doubleValue() <= upper.doubleValue();
        return "btw 在...之间处理器: [{}]" + JSONUtil.toJsonStr(list);
    }
}
