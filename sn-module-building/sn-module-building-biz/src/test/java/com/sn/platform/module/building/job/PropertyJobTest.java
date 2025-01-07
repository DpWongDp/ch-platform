package com.sn.platform.module.building.job;

import com.sn.platform.module.building.service.checkplan.CheckPlanService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class PropertyJobTest {

    @Resource
    private CheckPlanService checkPlanService;

    @Test
    void propertyJob() {
        checkPlanService.createPatrolOrder();
    }
}