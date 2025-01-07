package com.sn.platform.module.building.service.depreciationsummary;

import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.building.controller.admin.depreciationsummary.vo.DepreciationSummaryStatisticsRespVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * <h1>折旧汇总记录单元测试类</h1>
 */
@SpringBootTest
@Slf4j
public class DepreciationSummaryImplTest {

    @Autowired
    private DepreciationSummaryImpl depreciationSummary;

    @Test
    void test_statisticsValuableOfAccount() {
        final BigDecimal unexpected = BigDecimal.valueOf(20);

        TenantContextHolder.setIgnore(true);
        DepreciationSummaryStatisticsRespVO result = depreciationSummary.statisticsValuableOfAccount();
        assertNotNull(result);
        assertNotEquals(unexpected, result.getTotal());
        assertNotEquals(unexpected, result.getTotalThisMonth());
        assertNotEquals(unexpected, result.getTotalThisYear());
    }
}