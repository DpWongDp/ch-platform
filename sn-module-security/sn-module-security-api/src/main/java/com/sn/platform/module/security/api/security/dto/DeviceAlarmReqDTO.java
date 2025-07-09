package com.sn.platform.module.security.api.security.dto;

import lombok.Builder;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 设备报警请求数据传输对象（DTO）。
 * 用于接收设备报警相关的查询请求参数。
 */
@Data
@Builder
@Schema(description = "设备报警请求DTO类")
public class DeviceAlarmReqDTO {

    /**
     * 报警类型（YNAlarm用能警报，XFAlarm消防警报，AFAlarm安防警报，DEVAlarm设备报警）。
     */
    @Schema(description = "报警类型", example = "XFAlarm")
    private String alarmType;

    /**
     * 报警等级 （告警等级1紧急，2重要，3一般，4通知,详见字典(alarm_rules_level)）
     */
    @Schema(description = "报警等级(告警等级1紧急，2重要，3一般，4通知)", example = "1")
    private String alarmLevel;

    /**
     * 系统名称
     */
    @Schema(description = "系统名称", example = "视频监控系统")
    private String categoryName;

    /**
     * 系统名称
     */
    @Schema(description = "处理状态", example = "0")
    private Integer status;

    /**
     * 查询的开始时间，格式为字符串（例如：2022-03-16 10:57:19）。
     */
    @Schema(description = "开始时间", example = "2022-03-16 10:57:19")
    private String startTime;

    /**
     * 查询的结束时间，格式为字符串（例如：2022-03-16 11:57:19）。
     */
    @Schema(description = "结束时间", example = "2022-03-16 11:57:19")
    private String endTime;

    /**
     * 当前页码，用于分页查询。
     */
    @Schema(description = "当前页码", example = "1")
    private int pageNum;

    /**
     * 每页记录条数，用于分页查询。
     */
    @Schema(description = "每页记录条数", example = "10")
    private int pageSize;

}
