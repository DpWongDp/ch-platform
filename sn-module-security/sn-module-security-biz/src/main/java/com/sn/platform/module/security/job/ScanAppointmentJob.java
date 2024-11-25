package com.sn.platform.module.security.job;

import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.security.dal.mysql.appointment.VisitorAppointmentMapper;
import com.sn.platform.module.security.enums.appointment.VisitorAppointmentStateEnum;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@Slf4j
@AllArgsConstructor
public class ScanAppointmentJob {

    private final VisitorAppointmentMapper visitorAppointmentMapper;

    /**
     * 定时任务：扫描已预约但未到访的记录，并将其状态更新为已过期
     */
    @XxlJob("scanAppointment")
    @Transactional
    @TenantIgnore
    public void scanAppointment(){
        log.info("---------------开始执行扫描已预约但未到访的任务--------------");
        try {
            // 获取当前时间
            LocalDateTime now = LocalDateTime.now();

            // 获取 已预约 状态的代码
            Integer appointmentState = VisitorAppointmentStateEnum.APPOINTMENT.getCode();

            // 获取 未到访 状态的代码
            Integer expiredState = VisitorAppointmentStateEnum.NOT_VISITED.getCode();

            // 执行批量更新
            int updatedRows = visitorAppointmentMapper.expireAppointments(appointmentState, expiredState, now);

            log.info("成功更新 {} 条已预约但未到访的记录状态为 NOT_VISITED。", updatedRows);
        } catch (Exception e) {
            log.error("执行扫描已预约但未到访的任务时发生异常", e);
        }

        log.info("---------------结束执行扫描已预约但未到访的任务--------------");
    }
}