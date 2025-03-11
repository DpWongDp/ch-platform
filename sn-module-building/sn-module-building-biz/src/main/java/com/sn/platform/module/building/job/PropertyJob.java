package com.sn.platform.module.building.job;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.tenant.core.job.TenantJob;
import com.sn.platform.module.building.dal.dataobject.depreciationscheme.DepreciationSchemeDO;
import com.sn.platform.module.building.dal.mysql.depreciationscheme.DepreciationSchemeMapper;
import com.sn.platform.module.building.event.DepreciationDetailCreateEvent;
import com.sn.platform.module.building.service.checkorder.CheckOrderService;
import com.sn.platform.module.building.service.checkplan.CheckPlanService;
import com.sn.platform.module.building.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.building.service.patrolplan.PatrolPlanService;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.List;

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
    @Resource
    private DepreciationSchemeMapper depreciationSchemeMapper;
    @Resource
    private ApplicationEventPublisher eventPublisher;

    /**
     * 定时生成资产盘点任务
     * 执行频率:0 57 0 * * ? (每天00:57:00执行)
     */
    @TenantJob
    @XxlJob("propertyCreateJob")
    public void propertyJob() {
        try {
            checkPlanService.createCheckOrder();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyCreateJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }
    }

    /**
     * 定时更新盘点任务状态(将符合条件的【未开始】更新为【待处理】)
     * 执行频率:0 0,30 * * * ? (每30分钟执行一次)
     */
    @TenantJob
    @XxlJob("propertyProcessingJob")
    public void propertyProcessingJob() {
        try {
            // 更新资产盘点任务状态
            checkOrderService.updateCheckOrderStatus();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyProcessingJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }

    }

    /**
     * 定时校验盘点任务是否失效
     * 执行频率: 0 1 0 * * ? (每天00:01:00执行)
     */
    @TenantJob
    @XxlJob("propertyOvertimeJob")
    public void propertyOvertimeJob() {
        try {
            checkPlanService.timeoutTest();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyOvertimeJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }
    }

    /**
     * 定时刷新盘点工单状态为【超时未完成】
     * 执行频率: 0 * * * * ? (每分钟执行一次)
     */
    @TenantJob
    @XxlJob("propertyEndTimeJob")
    public void propertyEndTimeJob() {
        try {
            // 核对完成判断跟结束时间任务
            checkOrderService.handlerCompleted();
        } catch (Exception e) {
            log.error("[PropertyJob] propertyEndTimeJob 定时任务执行错误: [{}]", e.getLocalizedMessage(), e);
        }
    }

    /**
     * 定时任务-折旧
     * 执行频率：0 10 0 1 * ? (每月1号 00:10:00执行)
     */
    @TenantJob
    @XxlJob("depreciationJob")
    public void depreciationJob() {
        //获取启用的资产方案
        List<DepreciationSchemeDO> schemeList = depreciationSchemeMapper
                .selectList(DepreciationSchemeDO::getEnabled, 1);
        if (CollUtil.isNotEmpty(schemeList)) {
            schemeList.forEach(
                    scheme -> {
                        try{
                            eventPublisher.publishEvent(DepreciationDetailCreateEvent.of(scheme));
                        }catch (Exception e){
                            log.error("[PropertyJob] depreciationJob 定时任务执行错误: [{}],折旧方案id:[{}]",
                                    e.getLocalizedMessage(), scheme.getId(), e);
                        }
                    }
            );
        }
    }
}
