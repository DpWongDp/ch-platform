package com.sn.platform.module.rule.util;

import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.rule.enums.RuleConditionTypeEnum;

/**
 * @author laona
 * @since 2024-10-10
 */
public class ExpressUtils {
    
    
    
    /**
     * 是否超过阈值
     * @param target 上报值
     * @param destination 目标值(就是阈值)
     * @param symbol 符号，详细见 RuleConditionTypeEnum#condition
     * @return 超过阈值 -> true，不超过阈值 -> false
     */
    public static boolean overThresholds(String target, String destination, String symbol) {
        RuleConditionTypeEnum conditionTypeEnum = RuleConditionTypeEnum.of(symbol);
        switch (conditionTypeEnum) {
            case btw -> {
                // 在...之间 between =>  [left, right]
                String[] vals = destination.split(StrUtil.COMMA);
                double lower = NumberUtil.parseDouble(vals[0]);
                double upper = NumberUtil.parseDouble(vals[1]);
                // 上报值
                double tar = NumberUtil.parseDouble(target);
                return lower <= tar && tar <= upper;
            }
            case nbtw -> {
                // 不在...之间 not between => [无穷小, left) || (right, 无穷大]
                String[] vals = destination.split(StrUtil.COMMA);
                double lower = NumberUtil.parseDouble(vals[0]);
                double upper = NumberUtil.parseDouble(vals[1]);
                // 上报值
                double tar = NumberUtil.parseDouble(target);
                return tar < lower || tar > upper;
            }
            case eq -> {
                // 2025年5月9日：兼容比较字符串中含有 "false" "true" "1", "0" 的情况
                if (NumberUtil.isNumber(target) && NumberUtil.isNumber(destination)) {
                    double tar = NumberUtil.parseDouble(target);
                    double dest = NumberUtil.parseDouble(destination);
                    return tar == dest;
                }
                Boolean targetObj = BooleanUtil.toBooleanObject(target);
                Boolean destObj = BooleanUtil.toBooleanObject(destination);
                if (targetObj != null && destObj != null) {
                    return targetObj == destObj;
                }
                return false;
            }
            case lt -> {
                double tar = NumberUtil.parseDouble(target);
                double dest = NumberUtil.parseDouble(destination);
                return tar < dest;
            }
            case le -> {
                double tar = NumberUtil.parseDouble(target);
                double dest = NumberUtil.parseDouble(destination);
                return tar <= dest;
            }
            case ge -> {
                double tar = NumberUtil.parseDouble(target);
                double dest = NumberUtil.parseDouble(destination);
                return tar >= dest;
            }
            case gt -> {
                double tar = NumberUtil.parseDouble(target);
                double dest = NumberUtil.parseDouble(destination);
                return tar > dest;
            }
        }
        return false;
    }


}
