package com.sn.platform.module.security.api.alarm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlarmRecordSaveReqDTO {
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25042")
    private String id;

    @Schema(description = "告警名称", example = "赵六")
    private String alarmName;

    @Schema(description = "告警等级,详见字典(alarm_rules_level)")
    private Integer alarmLevel;

    @Schema(description = "告警时间")
    private LocalDateTime alarmTime;

    @Schema(description = "告警类型,详见字典(alarm_type_rule)", example = "2")
    private Integer alarmType;

    @Schema(description = "告警描述")
    private String alarmDesc;

    @Schema(description = "设备id", example = "7850")
    private String deviceId;

    @Schema(description = "设备名称", example = "赵六")
    private String deviceName;

    @Schema(description = "设备code")
    private String deviceCode;

    @Schema(description = "设备产品id", example = "6272")
    private String deviceProductId;

    @Schema(description = "设备产品名称", example = "赵六")
    private String deviceProductName;

    @Schema(description = "设备位置id", example = "8837")
    private String deviceSpaceId;

    @Schema(description = "设备点位")
    private String deviceSpace;

    @Schema(description = "处理状态,详见字典(alarm_record_status)", example = "1")
    private Integer status;

    @Schema(description = "处理时间")
    private LocalDateTime handleTime;

    @Schema(description = "处理人ID", example = "5121")
    private String handlerId;

    @Schema(description = "处理人名称", example = "芋艿")
    private String handlerName;

    @Schema(description = "处理人电话", example = "1234")
    private String handlerMobile;

    @Schema(description = "处理结果,详见字典(alarm_handle_result)")
    private Integer handleResult;

    @Schema(description = "处理意见")
    private String handleSuggestion;

    @Schema(description = "规则ID", example = "14043")
    private String ruleId;

    @Schema(description = "告警规则")
    private String alarmRule;

    @Schema(description = "设备规则引擎告警类型", example = "2")
    private String ruleType;
    /**
     * 耗时(ms)
     */
    @Schema(description = "耗时(ms)")
    private Long costTime;
}
