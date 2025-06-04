package com.sn.platform.module.maintenance.job;

import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.enums.WorkOrderType;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessTaskInstanceDTO;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.repairorder.RepairOrderDO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import com.sn.platform.module.maintenance.service.overtimeremindconfig.OvertimeRemindConfigService;
import com.sn.platform.module.maintenance.service.patrolorder.PatrolOrderService;
import com.sn.platform.module.maintenance.service.repairorder.RepairOrderService;
import com.sn.platform.module.maintenance.service.templateorder.TemplateOrderService;
import com.sn.platform.module.security.api.security.SecurityApi;
import com.sn.platform.module.security.api.security.dto.AlarmOrderRespDTO;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    private AdminUserApi adminUserApi;

    private SecurityApi securityApi;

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
            // 获取默认流程发起人
            TenantContextHolder.setTenantId(Long.valueOf(order.getTenantId()));
            TenantContextHolder.setIgnore(false);
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
            List<BpmProcessTaskInstanceDTO> taskInstanceList = bpmInstanceBizApi.getTaskInstance(order.getInstanceId()).getCheckedData();
            BpmProcessTaskInstanceDTO instanceDTO = taskInstanceList.get(0);
            LocalDateTime startTime = instanceDTO.getStartTime();
            if (shouldRemind(startTime, remindTime)) {
                // 执行提醒逻辑（如发送通知）
                NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
                reqDTO.setUserId(Long.valueOf(instanceDTO.getAssignee()));
                reqDTO.setTemplateCode("OVER_TIME_ORDER");
                Map<String, Object> paramMap = new HashMap<>();
                paramMap.put("orderId", order.getId());
                paramMap.put("orderType", 1);
                reqDTO.setTemplateParams(paramMap);
                sendRemind(reqDTO);
            }
        });
    }

    // 巡检工单处理
    private void handleInspectionOrders(Integer remindTime) {
        List<PatrolOrderDO> patrolOrderList = patrolOrderService.getOrderListNeedRemind();
        patrolOrderList.forEach(order -> {
            // 获取默认流程发起人
            TenantContextHolder.setTenantId(Long.valueOf(order.getTenantId()));
            TenantContextHolder.setIgnore(false);
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
            List<BpmProcessTaskInstanceDTO> taskInstanceList = bpmInstanceBizApi.getTaskInstance(order.getInstanceId()).getCheckedData();
            BpmProcessTaskInstanceDTO instanceDTO = taskInstanceList.get(0);
            LocalDateTime startTime = instanceDTO.getStartTime();
            if (shouldRemind(startTime, remindTime)) {
                // 执行提醒逻辑（如发送通知）
                NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
                reqDTO.setUserId(Long.valueOf(instanceDTO.getAssignee()));
                reqDTO.setTemplateCode("OVER_TIME_ORDER");
                Map<String, Object> paramMap = new HashMap<>();
                paramMap.put("orderId", order.getId());
                paramMap.put("orderType", 2);
                reqDTO.setTemplateParams(paramMap);
                sendRemind(reqDTO);
            }
        });
    }

    // 维修工单处理
    private void handleRepairOrders(Integer remindTime) {
        List<RepairOrderDO> repairOrderList = repairOrderService.getOrderNeedRemind();
        repairOrderList.forEach(order -> {
            // 获取默认流程发起人
            TenantContextHolder.setTenantId(order.getTenantId());
            TenantContextHolder.setIgnore(false);
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
            List<BpmProcessTaskInstanceDTO> taskInstanceList = bpmInstanceBizApi.getTaskInstance(order.getInstanceId()).getCheckedData();
            BpmProcessTaskInstanceDTO instanceDTO = taskInstanceList.get(0);
            LocalDateTime startTime = instanceDTO.getStartTime();
            if (shouldRemind(startTime, remindTime)) {
                // 执行提醒逻辑（如发送通知）
                NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
                reqDTO.setUserId(Long.valueOf(instanceDTO.getAssignee()));
                reqDTO.setTemplateCode("OVER_TIME_ORDER");
                Map<String, Object> paramMap = new HashMap<>();
                paramMap.put("orderId", order.getId());
                paramMap.put("orderType", 3);
                reqDTO.setTemplateParams(paramMap);
                sendRemind(reqDTO);
            }
        });
    }

    // 告警工单处理
    private void handleAlarmOrders(Integer remindTime) {
        // 实现逻辑类似上述工单类型
        List<AlarmOrderRespDTO> alarmOrderList = securityApi.getUnfinishedOrder().getCheckedData();
        alarmOrderList.forEach(order -> {
            LocalDateTime startTime = order.getCreateTime();
            if (!shouldRemind(startTime, remindTime)) {
                // 执行提醒逻辑（如发送通知）
                NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
                reqDTO.setUserId(Long.valueOf(order.getHandlerId()));
                reqDTO.setTemplateCode("OVER_TIME_ORDER");
                Map<String, Object> paramMap = new HashMap<>();
                paramMap.put("orderId", order.getId());
                paramMap.put("orderType", 4);
                reqDTO.setTemplateParams(paramMap);
                sendRemind(reqDTO);
            }
        });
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
    private void sendRemind(NotifySendSingleToUserReqDTO reqDTO) {
        log.info("触发工单提醒：{}", reqDTO);
        notifyMessageSendApi.sendSingleMessageToAdmin(reqDTO);
    }
}
