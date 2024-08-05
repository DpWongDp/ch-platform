package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author ZhangHuaHui
 * @description 设备规则引擎告警记录新增DTO
 * @date 2024/04/17 9:22
 */
@Data
@ToString(callSuper = true)
public class EventAlarmBusinessCreateDTO {


    @Schema(description = "告警时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime alarmTime;

    @Schema(description = "告警等级", requiredMode = Schema.RequiredMode.REQUIRED)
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
}
