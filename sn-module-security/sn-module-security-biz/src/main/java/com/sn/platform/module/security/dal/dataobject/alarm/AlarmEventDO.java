package com.sn.platform.module.security.dal.dataobject.alarm;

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
 * @author ZhangHH
 */
@TableName("security_event_alarm")
@KeySequence("event_alarm_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmEventDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 告警事件
     */
    private LocalDateTime alarmTime;
    /**
     * 告警等级
     */
    private Integer alarmLevel;
    /**
     * 告警类型（1门禁异常故障告警、2黑名单人员告警、3陌生人告警、4未穿戴安全帽告警、5未穿戴劳保服告警、6人员匹配告警、7玩手机告警、
     * 8打电话告警、9在离岗告警、10倒地告警、11人数异常告警、12车辆违停告警、13车辆超速告警、14声光报警、15高温告警、16明火告警、17烟雾告警,
     * 30超规范报警 31故障报警）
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
     * 处理状态 0待派单 1处理中 2已处理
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
     * 处理结果 <br/>
     * 自动消警、系统误报、手动消警、手动派单 {@code com.sn.platform.module.security.enums.alarm.AlarmHandleResultEnum} AlarmHandleResultEnum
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
     * 工单类型
     */
    private Integer orderType;
    /**
     * 工单名称
     */
    private String orderName;
    /**
     * 处理图片URL
     */
    private String handleUrl;
    /**
     * 设备位置
     */
    private String devicePlace;
    /**
     * 设备位置id
     */
    private String devicePlaceId;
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
