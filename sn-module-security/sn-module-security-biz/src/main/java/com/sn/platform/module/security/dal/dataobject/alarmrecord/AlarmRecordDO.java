package com.sn.platform.module.security.dal.dataobject.alarmrecord;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 告警记录 DO
 *
 * @author 京广超管
 */
@TableName("security_alarm_record")
@KeySequence("security_alarm_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlarmRecordDO extends BaseDO {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 告警名称
     */
    private String alarmName;
    /**
     * 告警等级,详见字典(alarm_rules_level)
     * -1非法占位符(无含义)，1紧急，2重要，3一般，4通知
     */
    private Integer alarmLevel;
    /**
     * 告警时间
     */
    private LocalDateTime alarmTime;
    /**
     * 告警类型,详见字典(alarm_type_rule)
     * 1安防报警，2能源报警，3故障报警,4设备离线告警
     */
    private Integer alarmType;
    /**
     * 告警描述
     */
    private String alarmDesc;
    /**
     * 设备id
     */
    private String deviceId;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 设备code
     */
    private String deviceCode;
    /**
     * 设备产品id
     */
    private String deviceProductId;
    /**
     * 设备产品名称
     */
    private String deviceProductName;
    /**
     * 设备位置id
     */
    private String deviceSpaceId;
    /**
     * 设备点位
     */
    private String deviceSpace;
    /**
     * 处理状态,详见字典(alarm_record_status) <br>
     * @see AlarmRecordStatusEnum 告警记录状态枚举类 ：0未确认，1已确认
     */
    private Integer status;
    /**
     * 处理时间
     */
    private LocalDateTime handleTime;
    /**
     * 处理人ID
     */
    private String handlerId;
    /**
     * 处理人名称
     */
    private String handlerName;
    /**
     * 处理结果,详见字典(alarm_handle_result)
     * 0系统误报，1自动消警，2手动消警，3手动派单
     */
    private Integer handleResult;
    /**
     * 处理意见
     */
    private String handleSuggestion;
    /**
     * 规则ID
     */
    private String ruleId;
    /**
     * 告警规则
     */
    private String alarmRule;
    /**
     * 设备规则引擎告警类型
     */
    private String ruleType;

}