package com.sn.platform.module.rules.util;

import cn.hutool.core.util.RandomUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.text.DecimalFormat;

/**
 * @author laona
 * @since 2024/3/26
 */
@Slf4j
class IdGenerateUtilTest {
    
    @Mock
    private IdGenerateUtil idGenerateUtil;
    
    @Test
    void nextRuleId() {
        String prefix = "GJGZ";
        Long delta = RandomUtil.randomLong(9999);
        DecimalFormat decimalFormat = new DecimalFormat("#00000000");
        String id = prefix + decimalFormat.format(delta);
        log.info("id: [{}]", id);
    }
}