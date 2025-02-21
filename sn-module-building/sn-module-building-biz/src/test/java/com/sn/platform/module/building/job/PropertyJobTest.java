package com.sn.platform.module.building.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.exceptions.ExceptionUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.tenant.core.service.TenantFrameworkService;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.building.service.checkplan.CheckPlanService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@SpringBootTest
class PropertyJobTest {

    @Resource
    private CheckPlanService checkPlanService;
    @Autowired
    private PropertyJob propertyJob;
    @Autowired
    private TenantFrameworkService tenantFrameworkService;

    @Test
    void propertyJob() {
        checkPlanService.createCheckOrder();
    }

    @Test
    void testPropertyJob() {
        // 获得租户列表
        List<Long> tenantIds = tenantFrameworkService.getTenantIds();
        if (CollUtil.isEmpty(tenantIds)) {
            return;
        }

        // 逐个租户，执行 Job
        Map<Long, String> results = new ConcurrentHashMap<>();
        tenantIds.parallelStream().forEach(tenantId -> {
            TenantUtils.execute(tenantId, () -> {
                try {
                    log.info("租户ID：{}", tenantId);
                    propertyJob.propertyJob();
                } catch (Throwable e) {
                    results.put(tenantId, ExceptionUtil.getRootCauseMessage(e));
                    // 打印异常
                    log.error(StrUtil.format("[多租户({}) 执行任务({})，发生异常：{}]",
                            tenantId, "propertyJob", ExceptionUtils.getStackTrace(e)));
                }
            });
        });
        // 如果 results 非空，说明发生了异常，标记 XXL-Job 执行失败
        if (CollUtil.isNotEmpty(results)) {
            log.error("results: [{}]", JSONUtil.toJsonStr(results));
        }
    }
}