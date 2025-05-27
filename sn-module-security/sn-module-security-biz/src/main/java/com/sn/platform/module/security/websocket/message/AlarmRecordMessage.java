package com.sn.platform.module.security.websocket.message;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>告警记录消息</h1>
 * @author laona
 * @since 2025/5/26
 */
@Data
public class AlarmRecordMessage implements Serializable {
    @Serial
    private static final long serialVersionUID = 4199269721690062569L;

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
