package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备管理告警 Excel VO
 *
 * @author tester11
 */
@Data
public class EventAlarmExcelVO {

    @ExcelProperty("id")
    private String id;

    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @ExcelProperty("告警等级")
    private Integer alarmLevel;

    @ExcelProperty("告警类型（device_alarm_type）")
    private Integer alarmType;

    @ExcelProperty("事件编码")
    private String eventCode;

    @ExcelProperty("设备id")
    private String deviceId;

    @ExcelProperty("设备code")
    private String deviceCode;

    @ExcelProperty("处理状态 0待处理 1已经派单 2已处理")
    private Integer status;

    @ExcelProperty("是否生成工单 true转换成1，false转换成0")
    private Integer isOrder;

    @ExcelProperty("是否误报 1正常 2误报")
    private Integer isFalse;

    @ExcelProperty("处理人")
    private String handlerId;

    @ExcelProperty("处理时间")
    private LocalDateTime handleTime;

    @ExcelProperty("处理结果")
    private String handleResult;

    @ExcelProperty("告警地点")
    private String alarmAddress;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("告警描述")
    private String alarmDesc;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("告警图片URL")
    private String photoUrl;

    @ExcelProperty("处理照片文件名   ----暂时废弃")
    private String handlePhoto;

    @ExcelProperty("流程id")
    private String flowId;

    @ExcelProperty("工单编号")
    private String orderCode;

    @ExcelProperty("工单名称")
    private String orderName;

    @ExcelProperty("处理图片URL")
    private String handleUrl;

    @ExcelProperty("设备点位")
    private String devicePlace;

    @ExcelProperty("录像回放地址")
    private String videoBackUrl;

    @ExcelProperty("第三方标识")
    private String deviceNameEn;

    @ExcelProperty("处理方式（0人工处理 1仅做记录）")
    private Integer dealType;

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("设备位置id")
    private String devicePlaceId;
    @ExcelProperty("预警阈值")
    private String alarmValue;

    @ExcelProperty("设备电流")
    private String electricCurrent;

    @ExcelProperty("设备电压")
    private String electricVoltage;
    @ExcelProperty("工单类型（device_alarm_type）")
    private Integer orderType;

    @ExcelProperty("告警子类型（device_alarm_child_type）")
    private String alarmChildType;

    @ExcelProperty("触发告警类型(1,根据告警规则触发.2.设备自动触发告警)")
    private Integer alarmTriggerType;
}
