package com.sn.platform.module.assets.api.device.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * 设备运行时长日志记录 DO
 *
 * @author 超级管理员
 */
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRunLogsDTO{

    /**
     * 主键ID
     */
    private Long id;
    /**
     * 设备code
     */
    private Long deviceId;
    /**
     * 运行开始时间
     */
    private LocalDateTime collectionTime;
    /**
     * 运行停止时间
     */
    private LocalDateTime lastCollectionTime;
    /**
     * 年
     */
    private Integer year;
    /**
     * 月
     */
    private Integer month;
    /**
     * 日
     */
    private Integer day;
    /**
     * 小时
     */
    private Integer hour;
    /**
     * 分
     */
    private Integer minute;
    /**
     * 运行时间(分钟)
     */
    private String runTime;

}
