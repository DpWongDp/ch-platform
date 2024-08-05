package com.sn.platform.module.security.mq.message.event;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 规则引擎告警发送消息
 *
 * @author ""
 */
@Data
public class EventAlarmSendMessage {

    @Schema(description = "告警时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级")
    private Integer alarmLevel;

    @Schema(description = "告警类型")
    private Integer alarmType;

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "告警描述")
    private String alarmDesc;

    @Schema(description = "告警规则")
    private String alarmRules;

    @Schema(description = "关联工艺")
    private String relatedProcesses;

    @Schema(description = "触发属性")
    private String triggerAttr;

    @Schema(description = "属性单位")
    private String attrUnit;

    @Schema(description = "告警数值")
    private String alarmValue;

    @Schema(description = "触发条件")
    private String triggerCon;

    @Schema(description = "'设备规则引擎告警类型'")
    private String deAlarmType;
    @Schema(description = "'父级告警类型(枚举:rules_rule_parent_type)'")
    private String deParentType;
}
