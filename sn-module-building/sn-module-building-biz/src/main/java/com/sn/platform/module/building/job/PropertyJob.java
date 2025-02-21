package com.sn.platform.module.building.job;

import com.sn.platform.framework.tenant.core.job.TenantJob;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
import com.sn.platform.module.building.service.checkplan.CheckPlanService;
import com.sn.platform.module.building.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.building.service.patrolplan.PatrolPlanService;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@AllArgsConstructor
@Slf4j
@Validated
@SuppressWarnings("unused")
public class PropertyJob {

    @Resource
    private PatrolPlanService patrolPlanService;
    @Resource
    private PatrolOrderService patrolOrderService;
    @Resource
    private CheckOrderService checkOrderService;
    @Resource
    private CheckPlanService checkPlanService;

    @TenantJob
    @XxlJob("propertyCreateJob")
    public void propertyJob() {
        try {
            // 生成当天的资产盘点任务
            checkPlanService.createCheckOrder();
            // 当天生成所有的巡更盘点工单记录任务
            patrolPlanService.createPatrolOrder();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyCreateJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }
    }

    @TenantJob
    @XxlJob("propertyProcessingJob")
    public void propertyProcessingJob() {
        try {
            // 更新资产盘点任务状态
            checkOrderService.updateCheckOrderStatus();
            // 核对待开始转换为待处理任务
            patrolPlanService.updatePatrolOrderStatus();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyProcessingJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }

    }

    @TenantJob
    @XxlJob("propertyOvertimeJob")
    public void propertyOvertimeJob() {
        try {
            // 巡更盘点计划超时任务
            patrolPlanService.timeoutTest();
            checkPlanService.timeoutTest();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyOvertimeJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }
    }

    @TenantJob
    @XxlJob("propertyEndTimeJob")
    public void propertyEndTimeJob() {
        try {
            // 核对完成判断跟结束时间任务
            patrolOrderService.handlerCompleted();
            checkOrderService.handlerCompleted();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyEndTimeJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }
    }
}
