package com.sn.platform.module.security.api.alarm.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>规则告警消息</h1>
 * @author laona
 * @since 2024-10-12
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RuleAlarmMessageDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -9002799755312904639L;
    /**
     * 规则ID
     */
    private String ruleId;
    /**
     * 设备规则引擎告警类型
     */
    private String ruleType;
    /**
     * 设备ID
     */
    private String deviceId;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 设备名称
     */
    private String deviceName;
    /**
     * 产品ID
     */
    private String deviceProductId;
    /**
     * 产品名成
     */
    private String deviceProductName;
    /**
     * 设备位置ID
     */
    private String deviceSpaceId;
    /**
     * 设备位置名称
     */
    private String deviceSpace;
    /**
     * 告警类型
     */
    private Integer alarmType;
    /**
     * 告警时间
     */
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    private LocalDateTime alarmTime;
    /**
     * 告警规则名称(或者ID)
     */
    private String alarmName;
    /**
     * 告警描述 <br/>
     * RuleTriggerVO#name[RuleTriggerVO#code] 当前值: this.getRequestData.payload
     * RuleTriggerVO#condition 阈值 RuleTriggerVO#threshold
     */
    private String alarmDesc;
    /**
     * 是否为消警消息
     * false: 告警消息，true 消警信息
     */
    private Boolean autoCancel;
    /**
     * 处理结果(节选)
     */
    private String handleResult;
    /**
     * 告警等级
     */
    private Integer alarmLevel;
    /**
     * 租户ID
     */
    private Long tenantId;
    
    public static RuleAlarmMessageDTO of() {
        return new RuleAlarmMessageDTO();
    }
    
}
