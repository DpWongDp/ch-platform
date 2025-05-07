package com.sn.platform.module.maintenance.job;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.maintenance.service.patrolplan.PatrolPlanService;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import com.sn.platform.module.maintenance.service.templateplan.TemplatePlanService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;

@Component
@AllArgsConstructor
@Slf4j
@Validated
public class MaintenanceJob {

    @Resource
    private PatrolOrderService patrolOrderService;

    @Resource
    private TemplateOrderService templateOrderService;

    @Resource
    private PatrolPlanService patrolPlanService;

    @Resource
    private TemplatePlanService templatePlanService;

    @XxlJob("maintenanceJob")
    public void maintenanceJob() {
        //处理计划生成工单
        //巡检
        try {
            patrolOrderService.createPatrolOrderByJob();
        }catch (Exception e) {
            log.error("巡检工单生成失败！异常信息:[{}]",e.getMessage());
        }
        //保养
        try{
            templateOrderService.createTemplateOrderByJob();
        }catch (Exception e) {
            log.error("保养工单生成失败！异常信息:[{}]",e.getMessage());
        }
    }

    @TenantIgnore
    @XxlJob("expirePlanJob")
    public void expirePlanJob() {
        try {
            //处理计划生成工单
            patrolPlanService.updateStatus();
            templatePlanService.updateStatus();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
