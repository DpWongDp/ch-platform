package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 设备管理告警分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class EventAlarmPageReqVO extends PageParam {

    @Schema(description = "告警时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] alarmTime;

    @Schema(description = "告警等级")
    private Integer alarmLevel;

    @Schema(description = "告警类型（device_alarm_type）", example = "1")
    private Integer alarmType;

    @Schema(description = "事件编码")
    private String eventCode;

    @Schema(description = "设备id", example = "16531")
    private String deviceId;

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "处理状态 0待处理 1已经派单 2已处理", example = "2")
    private Integer status;

    @Schema(description = "是否生成工单 true转换成1，false转换成0")
    private Integer isOrder;

    @Schema(description = "是否误报 1正常 2误报")
    private Integer isFalse;

    @Schema(description = "处理人", example = "14986")
    private String handlerId;

    @Schema(description = "处理时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] handleTime;

    @Schema(description = "处理结果")
    private String handleResult;

    @Schema(description = "告警地点")
    private String alarmAddress;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "告警描述")
    private String alarmDesc;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "告警图片URL", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "处理照片文件名   ----暂时废弃")
    private String handlePhoto;

    @Schema(description = "流程id", example = "26093")
    private String flowId;

    @Schema(description = "工单编号")
    private String orderCode;

    @Schema(description = "工单名称", example = "王五")
    private String orderName;

    @Schema(description = "处理图片URL", example = "https://www.iocoder.cn")
    private String handleUrl;

    @Schema(description = "设备点位")
    private String devicePlace;

    @Schema(description = "录像回放地址", example = "https://www.iocoder.cn")
    private String videoBackUrl;

    @Schema(description = "第三方标识")
    private String deviceNameEn;

    @Schema(description = "处理方式（0人工处理 1仅做记录）", example = "2")
    private Integer dealType;

    @Schema(description = "设备名称", example = "王五")
    private String deviceName;

    @Schema(description = "设备位置id", example = "22905")
    private String devicePlaceId;
    @Schema(description = "预警阈值")
    private String alarmValue;

    @Schema(description = "设备电流")
    private String electricCurrent;

    @Schema(description = "设备电压")
    private String electricVoltage;
    @Schema(description = "工单类型（device_alarm_type）", example = "2")
    private Integer orderType;

    @Schema(description = "告警子类型（device_alarm_child_type）", example = "1")
    private String alarmChildType;

    @Schema(description = "触发告警类型(1,根据告警规则触发.2.设备自动触发告警)", example = "2")
    private Integer alarmTriggerType;

}
