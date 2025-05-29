package com.sn.platform.module.maintenance.job;

import com.sn.platform.framework.common.enums.WorkOrderType;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceRespDTO;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.TemplateOrderExportReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import com.sn.platform.module.maintenance.service.overtimeremindconfig.OvertimeRemindConfigService;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@AllArgsConstructor
@Slf4j
public class OverTimeRemindJob {

    private OvertimeRemindConfigService overtimeRemindConfigService;

    private TemplateOrderService templateOrderService;

    private PatrolOrderService patrolOrderService;

    private RepairOrderService repairOrderService;

    private NotifyMessageSendApi notifyMessageSendApi;

    private BpmInstanceBizApi bpmInstanceBizApi;

    @XxlJob("overTimeRemindJob")
    public void overTimeRemindJob() {
        OvertimeRemindConfigPageReqVO pageReqVO = new OvertimeRemindConfigPageReqVO();
        pageReqVO.setStatus(1);
        List<OvertimeRemindConfigDO> configList = overtimeRemindConfigService.getAllOvertimeRemindConfigList(pageReqVO);

        configList.forEach(config -> {
            Integer remindTime = config.getRemindTime();
            String orderName = config.getOrderName();
            try {
                WorkOrderType orderType = WorkOrderType.fromOrderName(orderName);
                switch (orderType) {
                    case MAINTENANCE:
                        handleMaintenanceOrders(remindTime);
                        break;
                    case INSPECTION:
                        handleInspectionOrders(remindTime);
                        break;
                    case REPAIR:
                        handleRepairOrders(remindTime);
                        break;
                    case ALARM:
                        handleAlarmOrders(remindTime);
                        break;
                    default:
                        log.warn("未处理的工单类型: {}", orderType);
                }
            } catch (IllegalArgumentException e) {
                log.error("工单类型解析失败: {}", e.getMessage());
            }
        });
    }

    // 维保工单处理
    private void handleMaintenanceOrders(Integer remindTime) {
        List<TemplateOrderDO> templateOrderList = templateOrderService.getOrderListNeedRemind();
        templateOrderList.forEach(order -> {
            LocalDateTime updateTime = order.getUpdateTime();
            if (!shouldRemind(updateTime, remindTime)) {
                // 执行提醒逻辑（如发送通知）
                TenantContextHolder.setTenantId(1862435255707201537L);
                TenantContextHolder.setIgnore(true);
                CommonResult<BpmProcessInstanceRespDTO> myProcessInstance = bpmInstanceBizApi.getMyProcessInstance(order.getInstanceId());
//                BpmProcessInstanceRespDTO respDTO = bpmInstanceBizApi.getMyProcessInstance(order.getInstanceId()).getCheckedData();
                sendRemind(order);
            }
        });
    }

    // 巡检工单处理
    private void handleInspectionOrders(Integer remindTime) {
        List<PatrolOrderDO> patrolOrderList = patrolOrderService.getOrderListNeedRemind();
        patrolOrderList.forEach(order -> {
            LocalDateTime updateTime = order.getUpdateTime();
            if (shouldRemind(updateTime, remindTime)) {
                // 执行提醒逻辑
                sendRemind(order);
            }
        });
    }

    // 维修工单处理
    private void handleRepairOrders(Integer remindTime) {
        List<RepairOrderDO> repairOrderList = repairOrderService.getOrderNeedRemind();
        repairOrderList.forEach(order -> {
            LocalDateTime updateTime = order.getUpdateTime();
            if (shouldRemind(updateTime, remindTime)) {
                // 执行提醒逻辑
                sendRemind(order);
            }
        });
    }

    // 告警工单处理（根据实际需求实现）
    private void handleAlarmOrders(Integer remindTime) {
        // 实现逻辑类似上述工单类型
    }

    // 通用时间判断方法
    private boolean shouldRemind(LocalDateTime updateTime, Integer remindTime) {
        if (updateTime == null || remindTime == null || remindTime <= 0) {
            log.warn("无效的时间参数 updateTime:{} remindTime:{}", updateTime, remindTime);
            return false;
        }
        return updateTime.plusMinutes(remindTime).isAfter(LocalDateTime.now());
    }

    // 通用提醒方法
    private void sendRemind(Object order) {
        // 实现具体的提醒逻辑，例如：
        // 1. 通过消息队列发送通知
        // 2. 更新工单提醒状态
        // 3. 记录提醒日志等
        log.info("触发工单提醒：{}", order);
       /* NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
        reqDTO.setUserId();
        reqDTO.setTemplateCode();
        reqDTO.setTemplateParams();
        notifyMessageSendApi.sendSingleMessageToMember(reqDTO);*/
    }
}
