package com.sn.platform.module.security.dal.dataobject.eventalarm;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 安全管理告警 DO
 *
 * @author 系统管理员
 */
@TableName("security_event_alarm")
@KeySequence("security_event_alarm_seq")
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
    @TableId(type = IdType.ASSIGN_ID)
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
     * 告警类型(1安防报警、2能源报警、3故障报警)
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
     * 处理状态 1未确认，2已确认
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
     * 处理人电话
     */
    private String handlerMobile;
    /**
     * 处理时间
     */
    private LocalDateTime handleTime;
    /**
     * 处理结果<br/>
     * {@see AlarmHandleResultEnum} 告警记录处理结果枚举类
     */
    private String handleResult;
    /**
     * 处理意见
     */
    private String handleSuggestion;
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
     * 处理照片文件名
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
     * 工单类型（order_type）
     */
    private Integer orderType;
    /**
     * 工单名称
     */
    private String orderName;
    /**
     * 工单处理人
     */
    private String orderHandler;
    /**
     * 工单处理人手机号
     */
    private String orderHandlerMobile;
    /**
     * 工单状态
     */
    private Integer orderStatus;
    /**
     * 工单附件(json)
     */
    private String orderAttach;
    /**
     * 工单明说
     */
    private String orderRemarks;
    /**
     * 工单开始时间
     */
    private LocalDateTime orderStartTime;
    /**
     * 工单结束时间
     */
    private LocalDateTime orderEndTime;
    /**
     * 工单耗时
     */
    private Long orderUsage;
    /**
     * 是否解决(1是，0否)
     */
    private Boolean orderIsSolve;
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
     * 告警规则
     */
    private String alarmRules;
    /**
     * 关联工艺
     */
    private String relatedProcesses;
    /**
     * 触发属性
     */
    private String triggerAttr;
    /**
     * 触发属性名称
     */
    private String triggerName;
    /**
     * 属性单位
     */
    private String attrUnit;
    /**
     * 告警数值
     */
    private String alarmValue;
    /**
     * 触发条件
     */
    private String triggerCon;
    /**
     * 一体化平台确认
     */
    private Boolean platConfirm;
    /**
     * 低碳平台确认
     */
    private Boolean dtConfirm;
    /**
     * 设备规则引擎告警类型
     */
    private String deAlarmType;
    /**
     * 设备产品id
     */
    private String deviceProductId;
    /**
     * 设备产品名称
     */
    private String deviceProductName;
    /**
     * 规则ID
     */
    private String ruleId;

}