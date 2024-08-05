package com.sn.platform.module.risk.util;

import cn.hutool.cron.pattern.CronPattern;
import org.junit.jupiter.api.Test;

import java.util.Date;

/**
 * @author laona
 * @since 2023/12/26
 */
class RiskCronUtilTest {

    @Test
    void nextDateAfter() {
        Date date = RiskCronUtil.nextDateAfter(CronPattern.of("0 0 8 ? * 2"), new Date(), false);
        System.out.println("date = " + date);
    }
}