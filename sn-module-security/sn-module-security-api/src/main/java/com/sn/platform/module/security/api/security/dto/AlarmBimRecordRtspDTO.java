package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 报警数据传输对象（DTO）。
 * 用于表示报警信息，包括报警编码、报警类型、设备名称、报警描述等字段。
 */
@Data
@Schema(description = "报警数据传输对象")
public class AlarmBimRecordRtspDTO {

    /**
     * 报警事件编码。
     */
    @Schema(description = "报警事件编码")
    private String eventCode;

    /**
     * 报警事件名称。
     */
    @Schema(description = "告警名称")
    private String alarmName;

    /**
     * 报警位置id。
     */
    @Schema(description = "报警位置id")
    private String spaceId;

    /**
     * 报警类型。
     * 例如 XFAlarm: 消防报警、YNAlarm: 用能报警等。
     */
    @Schema(description = "报警类型")
    private String alarmType;

    /**
     * 报警级别。
     */
    @Schema(description = "报警级别")
    private String alarmLevel;

    /**
     * 报警时间。
     */
    @Schema(description = "报警时间")
    private LocalDateTime alarmTime;

    /**
     * 设备名称。
     */
    @Schema(description = "设备名称")
    private String deviceName;

    /**
     * 设备编号。
     */
    @Schema(description = "设备编号")
    private String deviceCode;

    /**
     * 报警位置。
     */
    @Schema(description = "报警位置")
    private String alarmLocation;

    /**
     * 报警描述。
     */
    @Schema(description = "报警描述")
    private String alarmDesc;

    /**
     * 处理人。
     */
    @Schema(description = "处理人")
    private String handler;

    /**
     * 处理时间。
     */
    @Schema(description = "处理时间")
    private LocalDateTime handleTime;

    /**
     * 处理结果。
     */
    @Schema(description = "处理结果")
    private String handleResult;

    /**
     * 状态。
     */
    @Schema(description = "状态")
    private String status;

    /**
     * 访客信息。
     */
    @Schema(description = "访客信息")
    private String visitor;

    /**
     * 开始时间。
     */
    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    /**
     * 结束时间。
     */
    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    /**
     * 值。
     */
    @Schema(description = "报警值")
    private String value;

    /**
     * 唯一标识。
     */
    @Schema(description = "唯一标识")
    private String id;

    /**
     * 创建人。
     */
    @Schema(description = "创建人")
    private String createBy;

    /**
     * 创建人姓名。
     */
    @Schema(description = "创建人姓名")
    private String createName;

    /**
     * 创建时间。
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 更新人。
     */
    @Schema(description = "更新人")
    private String updateBy;

    /**
     * 更新时间。
     */
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    /**
     * 备注信息。
     */
    @Schema(description = "备注信息")
    private String remarks;

    /**
     * 系统名称
     */
    @Schema(description = "系统名称")
    private String categoryName;

}

