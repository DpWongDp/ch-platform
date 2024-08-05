package com.sn.platform.module.assets.dal.dataobject.eventalarm;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 设备管理告警 DO
 *
 * @author tester11
 */
@TableName("assets_event_alarm")
@KeySequence("assets_event_alarm_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventAlarmDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 告警时间
     */
    private LocalDateTime alarmTime;
    /**
     * 告警等级
     */
    private Integer alarmLevel;
    /**
     * 告警类型（device_alarm_type）
     */
    private Integer alarmType;
    /**
     * 事件编码
     */
    private String eventCode;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 设备code
     */
    private String deviceCode;
    /**
     * 处理状态 0待处理 1已经派单 2已处理
     */
    private Integer status;
    /**
     * 是否生成工单 true转换成1，false转换成0
     */
    private Integer isOrder;
    /**
     * 是否误报 1正常 2误报
     */
    private Integer isFalse;
    /**
     * 处理人
     */
    private String handlerId;
    /**
     * 处理时间
     */
    private LocalDateTime handleTime;
    /**
     * 处理结果
     */
    private String handleResult;
    /**
     * 告警地点
     */
    private String alarmAddress;
    /**
     * 告警描述
     */
    private String alarmDesc;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 告警图片URL
     */
    private String photoUrl;
    /**
     * 处理照片文件名   ----暂时废弃
     */
    private String handlePhoto;
    /**
     * 流程id
     */
    private String flowId;
    /**
     * 工单编号
     */
    private String orderCode;
    /**
     * 工单名称
     */
    private String orderName;
    /**
     * 处理图片URL
     */
    private String handleUrl;
    /**
     * 设备点位
     */
    private String devicePlace;
    /**
     * 录像回放地址
     */
    private String videoBackUrl;
    /**
     * 第三方标识
     */
    private String deviceNameEn;
    /**
     * 处理方式（0人工处理 1仅做记录）
     */
    private Integer dealType;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备位置id
     */
    private String devicePlaceId;
    /**
     * 预警阈值
     */
    private String alarmValue;
    /**
     * 设备电流
     */
    private String electricCurrent;
    /**
     * 设备电压
     */
    private String electricVoltage;
    /**
     * 工单类型（device_alarm_type）
     */
    private Integer orderType;
    /**
     * 告警子类型（device_alarm_child_type）
     */
    private String alarmChildType;
    /**
     * 触发告警类型(1,根据告警规则触发.2.设备自动触发告警)
     */
    private Integer alarmTriggerType;
}
