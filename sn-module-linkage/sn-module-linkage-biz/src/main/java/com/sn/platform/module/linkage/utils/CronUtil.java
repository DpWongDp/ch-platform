package com.sn.platform.module.linkage.utils;

import com.cronutils.model.Cron;
import com.cronutils.model.CronType;
import com.cronutils.model.definition.CronDefinition;
import com.cronutils.model.definition.CronDefinitionBuilder;
import com.cronutils.parser.CronParser;

/**
 * Created by TangXiangLin on 2023-05-31 21:55
 * Cron表达式
 */
public class CronUtil {

    /** Cron表达式合法性校验 */
    public static boolean validExpression(String expression){
        try {
            CronDefinition definition = CronDefinitionBuilder.instanceDefinitionFor(CronType.QUARTZ);
            CronParser cronParser = new CronParser(definition);
            Cron cron = cronParser.parse(expression);
        } catch (IllegalArgumentException  e) {
           return false;
        }
        return true;
    }
}
