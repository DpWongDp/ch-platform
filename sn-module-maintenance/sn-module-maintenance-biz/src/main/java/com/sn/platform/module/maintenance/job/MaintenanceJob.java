package com.sn.platform.module.maintenance.job;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.job.TenantJob;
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
            String params = XxlJobHelper.getJobParam();
            if(StrUtil.isEmpty(params)){
                return;
            }
            JSONObject jobParams = JSONUtil.parseObj(params);
            // TODO 暂时设置默认租户,后面根据实际业务整改
            TenantContextHolder.setTenantId(jobParams.getLong("tenantId"));
            TenantContextHolder.setIgnore(false);

            //处理计划生成工单
            patrolOrderService.createPatrolOrderByJob(jobParams.getStr("userId"));
            templateOrderService.createTemplateOrderByJob(jobParams.getStr("userId"));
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
