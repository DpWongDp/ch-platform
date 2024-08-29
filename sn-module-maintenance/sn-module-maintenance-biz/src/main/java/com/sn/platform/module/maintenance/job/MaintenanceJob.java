package com.sn.platform.module.maintenance.job;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.maintenance.service.patrolplan.PatrolPlanService;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import com.sn.platform.module.maintenance.service.templateplan.TemplatePlanService;
import com.xxl.job.core.context.XxlJobHelper;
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
    public void emergencyMonthJob() {
        try {
            String param= XxlJobHelper.getJobParam();
            String[]methodParams =param.split(",");
            System.out.println("数据:"+methodParams);
            //处理计划生成工单
            patrolOrderService.createPatrolOrderByJob(methodParams[0]);
            templateOrderService.createTemplateOrderByJob(methodParams[1]);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
        @XxlJob("expirePlanJob")
        public void  expirePlanJob() {
            try {
                //处理计划生成工单
                patrolPlanService.updateStatus();
                templatePlanService.updateStatus();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
}
