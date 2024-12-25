package com.sn.platform.module.building.job;

import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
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
public class PropertyJob {

    @Resource
    private PatrolPlanService patrolPlanService;
    @Resource
    private PatrolOrderService patrolOrderService;
    @Resource
    private CheckOrderService checkOrderService;
    @Resource
    private CheckPlanService checkPlanService;
    @XxlJob("propertyCreateJob")
    public void propertyJob() {
         //当天生成所有的巡更盘点工单记录任务
        try {
            // TODO 暂时设置默认租户,后面根据实际业务整改
            TenantContextHolder.setTenantId(1L);
            TenantContextHolder.setIgnore(false);
        checkPlanService.createPatrolOrder();
        patrolPlanService.createPatrolOrder();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @XxlJob("propertyProcessingJob")
    public void propertyProcessingJob() {
        try {
            // TODO 暂时设置默认租户,后面根据实际业务整改
            TenantContextHolder.setTenantId(1L);
            TenantContextHolder.setIgnore(false);
            //核对待开始转换为待处理任务
            patrolPlanService.updatePatrolOrderStatus();
            checkOrderService.updatePatrolOrderStatus();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    @XxlJob("propertyOvertimeJob")
    public void propertyOvertimeJob() {
        //巡更盘点计划超时任务
        try {
            // TODO 暂时设置默认租户,后面根据实际业务整改
            TenantContextHolder.setTenantId(1L);
            TenantContextHolder.setIgnore(false);
        patrolPlanService.timeoutTest();
        checkPlanService.timeoutTest();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @XxlJob("propertyEndTimeJob")
    public void propertyEndTimeJob() {
        try {
            // TODO 暂时设置默认租户,后面根据实际业务整改
            TenantContextHolder.setTenantId(1L);
            TenantContextHolder.setIgnore(false);
        //核对完成判断跟结束时间任务
        patrolOrderService.handlerCompleted();
        checkOrderService.handlerCompleted();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
