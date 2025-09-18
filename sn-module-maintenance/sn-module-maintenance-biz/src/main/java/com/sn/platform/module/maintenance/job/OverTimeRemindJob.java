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
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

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
                        processOrdersBatch(
                                templateOrderService::getOrderListNeedRemind,
                                this::extractTemplateOrderInfo,
                                remindTime,
                                orderType
                        );
                        break;
                    case INSPECTION:
                        processOrdersBatch(
                                patrolOrderService::getOrderListNeedRemind,
                                this::extractPatrolOrderInfo,
                                remindTime,
                                orderType
                        );
                        break;
                    case REPAIR:
                        processOrdersBatch(
                                repairOrderService::getOrderNeedRemind,
                                this::extractRepairOrderInfo,
                                remindTime,
                                orderType
                        );
                        break;
                    case ALARM:
                        handleAlarmOrdersBatch(remindTime);
                        break;
                    default:
                        log.warn("未处理的工单类型: {}", orderType);
                }
            } catch (IllegalArgumentException e) {
                log.error("工单类型'{}'解析失败: {}", orderName, e.getMessage(), e);
            }
        });
    }

    // 批量处理方法（通用BPM工单）
    private <T> void processOrdersBatch(
            Supplier<List<T>> orderSupplier,
            Function<T, OrderInfo> orderInfoExtractor,
            Integer remindTime,
            WorkOrderTypeEnum orderType
    ) {
        List<T> orders = Optional.ofNullable(orderSupplier.get()).orElse(Collections.emptyList());
        if (orders.isEmpty()) {
            log.debug("未找到需要处理的{}", orderType.getOrderName());
            return;
        }

        // 按租户分组处理
        Map<Long, List<T>> ordersByTenant = orders.stream()
                .collect(Collectors.groupingBy(order -> orderInfoExtractor.apply(order).getTenantId()));

        ordersByTenant.forEach((tenantId, tenantOrders) -> {
            processTenantOrdersBatch(tenantOrders, orderInfoExtractor, remindTime, orderType, tenantId);
        });
    }

    // 租户级别批量处理（BPM工单）
    private <T> void processTenantOrdersBatch(
            List<T> orders,
            Function<T, OrderInfo> orderInfoExtractor,
            Integer remindTime,
            WorkOrderTypeEnum orderType,
            Long tenantId
    ) {
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);

        try {
            // 设置用户上下文
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUserWithOutDpm().getUncheckedData();
            LoginUser loginUser = new LoginUser();
            loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
            loginUser.setId(userRespDTO.getId());
            SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);

            // 收集所有需要检查的工单信息
            Map<Long, List<String>> userOrderMap = new HashMap<>();
            Map<String, OrderRemindInfo> orderRemindMap = new HashMap<>();

            for (T order : orders) {
                OrderInfo orderInfo = orderInfoExtractor.apply(order);

                // 获取BPM任务实例
                List<BpmProcessTaskInstanceDTO> taskInstances = bpmInstanceBizApi
                        .getTaskInstance(orderInfo.getInstanceId()).getCheckedData();

                if (CollectionUtils.isEmpty(taskInstances)) {
                    log.warn("未找到任务实例: {}", orderInfo.getInstanceId());
                    continue;
                }

                BpmProcessTaskInstanceDTO taskInstance = taskInstances.get(0);
                if (shouldRemind(taskInstance.getStartTime(), remindTime)) {
                    Long userId = Long.valueOf(taskInstance.getAssignee());
                    String orderId = orderInfo.getOrderId();

                    userOrderMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(orderId);
                    orderRemindMap.put(orderId, new OrderRemindInfo(userId, orderId, orderType));
                }
            }

            if (userOrderMap.isEmpty()) {
                log.debug("租户{}没有需要提醒的{}", tenantId, orderType.getOrderName());
                return;
            }

            // 批量检查已存在的提醒
            userOrderMap.forEach((userId, orderIds) -> {
                Set<String> existingOrderIds = notifyMessageSendApi
                        .getExistingNotifyOrderIds(userId, "OVER_TIME_ORDER", orderIds)
                        .getCheckedData();

                // 发送不存在的提醒
                int newNotifications = 0;
                for (String orderId : orderIds) {
                    if (!existingOrderIds.contains(orderId)) {
                        OrderRemindInfo remindInfo = orderRemindMap.get(orderId);
                        sendNotificationDirect(remindInfo.getUserId(), remindInfo.getOrderId(), remindInfo.getOrderType());
                        newNotifications++;
                    }
                }

                log.info("租户{}，用户{}：{}{}个，已存在提醒{}个，新发送{}个",
                        tenantId, userId, orderType.getOrderName(), orderIds.size(),
                        existingOrderIds.size(), newNotifications);
            });

        } catch (Exception e) {
            log.error("批量处理租户{}的{}时发生异常", tenantId, orderType.getOrderName(), e);
        } finally {
            TenantContextHolder.clear();
        }
    }

    // 告警工单批量处理方法
    private void handleAlarmOrdersBatch(Integer remindTime) {
        List<AlarmOrderRespDTO> alarmOrderList = Optional.ofNullable(
                securityApi.getUnfinishedOrder().getCheckedData()
        ).orElse(Collections.emptyList());

        if (alarmOrderList.isEmpty()) {
            log.debug("未找到需要处理的告警工单");
            return;
        }

        // 按租户分组处理
        Map<String, List<AlarmOrderRespDTO>> ordersByTenant = alarmOrderList.stream()
                .collect(Collectors.groupingBy(AlarmOrderRespDTO::getTenantId));

        ordersByTenant.forEach((tenantId, tenantOrders) -> {
            processAlarmOrdersByTenant(tenantOrders, remindTime, tenantId);
        });
    }

    // 租户级别告警工单批量处理
    private void processAlarmOrdersByTenant(
            List<AlarmOrderRespDTO> alarmOrders,
            Integer remindTime,
            String tenantId
    ) {
        TenantContextHolder.setTenantId(Long.valueOf(tenantId));
        TenantContextHolder.setIgnore(false);

        try {
            // 设置用户上下文
            AdminUserRespDTO userRespDTO = adminUserApi.getProcessUserWithOutDpm().getUncheckedData();
            if (userRespDTO != null) {
                LoginUser loginUser = new LoginUser();
                loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
                loginUser.setId(userRespDTO.getId());
                SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
            }

            // 收集需要提醒的告警工单信息
            Map<Long, List<String>> userOrderMap = new HashMap<>();
            Map<String, AlarmRemindInfo> alarmRemindMap = new HashMap<>();

            for (AlarmOrderRespDTO order : alarmOrders) {
                if (shouldRemind(order.getCreateTime(), remindTime)) {
                    Long userId = Long.valueOf(order.getHandlerId());
                    String orderId = order.getId();

                    userOrderMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(orderId);
                    alarmRemindMap.put(orderId, new AlarmRemindInfo(userId, orderId, order));
                }
            }

            if (userOrderMap.isEmpty()) {
                log.debug("租户{}没有需要提醒的告警工单", tenantId);
                return;
            }

            // 批量检查已存在的提醒
            userOrderMap.forEach((userId, orderIds) -> {
                Set<String> existingOrderIds = notifyMessageSendApi
                        .getExistingNotifyOrderIds(userId, "OVER_TIME_ORDER", orderIds)
                        .getCheckedData();

                // 发送不存在的提醒
                int newNotifications = 0;
                for (String orderId : orderIds) {
                    if (!existingOrderIds.contains(orderId)) {
                        AlarmRemindInfo remindInfo = alarmRemindMap.get(orderId);
                        sendNotificationDirect(remindInfo.getUserId(), remindInfo.getOrderId(), WorkOrderTypeEnum.ALARM);
                        newNotifications++;
                    }
                }

                log.info("租户{}，用户{}：告警工单{}个，已存在提醒{}个，新发送{}个",
                        tenantId, userId, orderIds.size(), existingOrderIds.size(), newNotifications);
            });

        } catch (Exception e) {
            log.error("批量处理租户{}的告警工单时发生异常", tenantId, e);
        } finally {
            TenantContextHolder.clear();
        }
    }

    // 直接发送通知（不再检查重复）
    private void sendNotificationDirect(Long userId, String orderId, WorkOrderTypeEnum orderType) {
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

    // 信息提取方法
    private OrderInfo extractTemplateOrderInfo(TemplateOrderDO order) {
        return new OrderInfo(Long.valueOf(order.getTenantId()), order.getInstanceId(), String.valueOf(order.getId()));
    }

    private OrderInfo extractPatrolOrderInfo(PatrolOrderDO order) {
        return new OrderInfo(Long.valueOf(order.getTenantId()), order.getInstanceId(), String.valueOf(order.getId()));
    }

    private OrderInfo extractRepairOrderInfo(RepairOrderDO order) {
        return new OrderInfo(order.getTenantId(), order.getInstanceId(), String.valueOf(order.getId()));
    }

    // 辅助类
    @Data
    @AllArgsConstructor
    private static class OrderInfo {
        private Long tenantId;
        private String instanceId;
        private String orderId;
    }

    @Data
    @AllArgsConstructor
    private static class OrderRemindInfo {
        private Long userId;
        private String orderId;
        private WorkOrderTypeEnum orderType;
    }

    @Data
    @AllArgsConstructor
    private static class AlarmRemindInfo {
        private Long userId;
        private String orderId;
        private AlarmOrderRespDTO alarmOrder;
    }
}
