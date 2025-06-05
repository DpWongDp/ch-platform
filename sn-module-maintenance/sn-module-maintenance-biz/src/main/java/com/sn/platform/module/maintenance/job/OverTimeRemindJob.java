package com.sn.platform.module.maintenance.job;

import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.enums.WorkOrderTypeEnum;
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
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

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
                WorkOrderTypeEnum orderType = WorkOrderTypeEnum.fromOrderName(orderName);
                switch (orderType) {
                    case MAINTENANCE:
                        processOrders(
                                templateOrderService::getOrderListNeedRemind,
                                this::handleTemplateOrder,
                                remindTime,
                                orderType
                        );
                        break;
                    case INSPECTION:
                        processOrders(
                                patrolOrderService::getOrderListNeedRemind,
                                this::handlePatrolOrder,
                                remindTime,
                                orderType
                        );
                        break;
                    case REPAIR:
                        processOrders(
                                repairOrderService::getOrderNeedRemind,
                                this::handleRepairOrder,
                                remindTime,
                                orderType
                        );
                        break;
                    case ALARM:
                        handleAlarmOrders(remindTime);
                        break;
                    default:
                        log.warn("未处理的工单类型: {}", orderType);
                }
            } catch (IllegalArgumentException e) {
                log.error("工单类型'{}'解析失败: {}", orderName, e.getMessage(), e);
            }
        });
    }

    private <T> void processOrders(
            Supplier<List<T>> orderSupplier,
            BiConsumer<T, Integer> orderProcessor, // 改为BiConsumer
            Integer remindTime,
            WorkOrderTypeEnum orderType
    ) {
        List<T> orders = Optional.ofNullable(orderSupplier.get()).orElse(Collections.emptyList());
        if (orders.isEmpty()) {
            log.debug("未找到需要处理的{}", orderType.getOrderName());
            return;
        }

        orders.forEach(order -> {
            try {
                orderProcessor.accept(order, remindTime); // 传递remindTime
            } catch (Exception e) {
                log.error("处理{}时发生异常", orderType.getOrderName(), e);
            }
        });
    }

    // 维保工单处理 - 现在接受remindTime参数
    private void handleTemplateOrder(TemplateOrderDO order, Integer remindTime) {
        processOrder(
                () -> Long.valueOf(order.getTenantId()),
                order::getInstanceId,
                taskInstance -> {
                    if (shouldRemind(taskInstance.getStartTime(), remindTime)) {
                        sendNotification(
                                Long.valueOf(taskInstance.getAssignee()),
                                String.valueOf(order.getId()),
                                WorkOrderTypeEnum.MAINTENANCE
                        );
                    }
                }
        );
    }

    // 巡检工单处理 - 现在接受remindTime参数
    private void handlePatrolOrder(PatrolOrderDO order, Integer remindTime) {
        processOrder(
                () -> Long.valueOf(order.getTenantId()),
                order::getInstanceId,
                taskInstance -> {
                    if (shouldRemind(taskInstance.getStartTime(), remindTime)) {
                        sendNotification(
                                Long.valueOf(taskInstance.getAssignee()),
                                String.valueOf(order.getId()),
                                WorkOrderTypeEnum.INSPECTION
                        );
                    }
                }
        );
    }

    // 维修工单处理 - 现在接受remindTime参数
    private void handleRepairOrder(RepairOrderDO order, Integer remindTime) {
        processOrder(
                order::getTenantId,
                order::getInstanceId,
                taskInstance -> {
                    if (shouldRemind(taskInstance.getStartTime(), remindTime)) {
                        sendNotification(
                                Long.valueOf(taskInstance.getAssignee()),
                                String.valueOf(order.getId()),
                                WorkOrderTypeEnum.REPAIR
                        );
                    }
                }
        );
    }

    // 工单处理逻辑 - 现在只需要传递Consumer
    private void processOrder(
            Supplier<Long> tenantIdSupplier,
            Supplier<String> instanceIdSupplier,
            Consumer<BpmProcessTaskInstanceDTO> notificationSender
    ) {
        Long tenantId = tenantIdSupplier.get();
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);

        try {
            // 设置流程发起人
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);

            // 获取任务实例
            String instanceId = instanceIdSupplier.get();
            List<BpmProcessTaskInstanceDTO> taskInstances = bpmInstanceBizApi.getTaskInstance(instanceId).getCheckedData();

            if (CollectionUtils.isEmpty(taskInstances)) {
                log.warn("未找到任务实例: {}", instanceId);
                return;
            }

            // 直接使用notificationSender回调
            notificationSender.accept(taskInstances.get(0));
        } catch (Exception e) {
            log.error("处理租户{}的工单时发生异常", tenantId, e);
        } finally {
            TenantContextHolder.clear();
        }
    }

    // 告警工单处理 - 已添加租户上下文
    private void handleAlarmOrders(Integer remindTime) {
        List<AlarmOrderRespDTO> alarmOrderList = Optional.ofNullable(
                securityApi.getUnfinishedOrder().getCheckedData()
        ).orElse(Collections.emptyList());

        alarmOrderList.forEach(order -> {
            // 获取租户ID（根据实际情况调整）
            String tenantId = order.getTenantId();

            TenantContextHolder.setTenantId(Long.valueOf(tenantId));
            TenantContextHolder.setIgnore(false);

            try {
                // 设置用户上下文（与BPM工单一致）
                AdminUserRespDTO userRespDTO = adminUserApi.getProcessUser().getUncheckedData();
                if (userRespDTO != null) {
                    LoginUser loginUser = new LoginUser();
                    loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
                    loginUser.setId(userRespDTO.getId());
                    SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
                }

                if (shouldRemind(order.getCreateTime(), remindTime)) {
                    sendNotification(
                            Long.valueOf(order.getHandlerId()),
                            order.getId(),
                            WorkOrderTypeEnum.ALARM
                    );
                }
            } catch (Exception e) {
                log.error("处理告警工单{}时发生异常", order.getId(), e);
            } finally {
                TenantContextHolder.clear();
            }
        });
    }

    // 发送通知
    private void sendNotification(Long userId, String orderId, WorkOrderTypeEnum orderType) {
        NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
        reqDTO.setUserId(userId);
        reqDTO.setTemplateCode("OVER_TIME_ORDER");

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("orderId", orderId);
        paramMap.put("orderType", orderType.getOrderType());
        reqDTO.setTemplateParams(paramMap);

        log.info("发送{}提醒: 用户={}, 工单={}", orderType.getOrderName(), userId, orderId);
        notifyMessageSendApi.sendSingleMessageToAdmin(reqDTO);
    }

    // 时间判断
    private boolean shouldRemind(LocalDateTime startTime, Integer remindTime) {
        if (startTime == null) {
            log.warn("开始时间为空");
            return false;
        }

        if (remindTime == null || remindTime <= 0) {
            log.warn("无效的提醒时间: {}", remindTime);
            return false;
        }

        return startTime.plusMinutes(remindTime).isBefore(LocalDateTime.now());
    }
}