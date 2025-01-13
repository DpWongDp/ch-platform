package com.sn.platform.module.assets.mqtt.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>规则告警消息</h1>
 * @author laona
 * @since 2024-10-12
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlarmMessageVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -9002799755312904639L;

    /**
     * 第三方标识
     */
    private String thirdId;
    /**
     * 告警类型
     */
    private Integer alarmType;
    /**
     * 告警时间（时间戳）
     */
    private Long alarmTime;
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
     * true: 告警消息，false 消警信息
     */
    private Boolean autoCancel;
    /**
     * 告警等级
     */
    private Integer alarmLevel;

    public static AlarmMessageVO of() {
        return new AlarmMessageVO();
    }
    
}
