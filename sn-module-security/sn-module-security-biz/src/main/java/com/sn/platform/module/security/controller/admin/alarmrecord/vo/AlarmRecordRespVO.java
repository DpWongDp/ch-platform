package com.sn.platform.module.security.controller.admin.alarmrecord.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.infra.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 告警记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AlarmRecordRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25042")
    @ExcelProperty("id")
    private String id;

    @Schema(description = "告警名称", example = "赵六")
    @ExcelProperty("告警名称")
    private String alarmName;

    @Schema(description = "告警等级,详见字典(alarm_rules_level)")
    @ExcelProperty(value = "告警等级", converter = DictConvert.class)
    @DictFormat(value = DictTypeConstants.ALARM_LEVEL)
    private Integer alarmLevel;

    @Schema(description = "告警时间")
    @ExcelProperty("告警时间")
    private LocalDateTime alarmTime;

    @Schema(description = "告警类型,详见字典(alarm_type_rule)", example = "2")
    @ExcelProperty(value = "告警类型", converter = DictConvert.class)
    @DictFormat(value = DictTypeConstants.ALARM_TYPE_RULE)
    private Integer alarmType;

    @Schema(description = "告警描述")
    @ExcelProperty("告警描述")
    private String alarmDesc;

    @Schema(description = "设备id", example = "7850")
    @ExcelProperty("设备id")
    private String deviceId;

    @Schema(description = "设备名称", example = "赵六")
    @ExcelProperty("设备名称")
    private String deviceName;

    @Schema(description = "设备code")
    @ExcelProperty("设备code")
    private String deviceCode;

    @Schema(description = "设备产品id", example = "6272")
    @ExcelProperty("设备产品id")
    private String deviceProductId;

    @Schema(description = "设备产品名称", example = "赵六")
    @ExcelProperty("设备产品名称")
    private String deviceProductName;

    @Schema(description = "设备位置id", example = "8837")
    @ExcelProperty("设备位置id")
    private String deviceSpaceId;

    @Schema(description = "设备点位")
    @ExcelProperty("设备点位")
    private String deviceSpace;

    @Schema(description = "处理状态,详见字典(alarm_record_status)", example = "1")
    @ExcelProperty(value = "处理状态", converter = DictConvert.class)
    @DictFormat(value = DictTypeConstants.ALARM_RECORD_STATUS)
    private Integer status;

    @Schema(description = "处理时间")
    @ExcelProperty("处理时间")
    private LocalDateTime handleTime;

    @Schema(description = "处理人ID", example = "5121")
    @ExcelProperty("处理人ID")
    private String handlerId;

    @Schema(description = "处理人名称", example = "芋艿")
    @ExcelProperty("处理人名称")
    private String handlerName;

    @Schema(description = "处理结果,详见字典(alarm_handle_result)")
    @ExcelProperty(value = "处理结果", converter = DictConvert.class)
    @DictFormat(value = DictTypeConstants.ALARM_HANDLE_RESULT)
    private Integer handleResult;

    @Schema(description = "处理意见")
    @ExcelProperty("处理意见")
    private String handleSuggestion;

    @Schema(description = "规则ID", example = "14043")
    @ExcelProperty("规则ID")
    private String ruleId;

    @Schema(description = "告警规则")
    @ExcelProperty("告警规则")
    private String alarmRule;

    @Schema(description = "设备规则引擎告警类型,详见字典(alarm_rule_type)", example = "2")
    @ExcelProperty(value = "设备规则引擎告警类型", converter = DictConvert.class)
    @DictFormat(value = DictTypeConstants.ALARM_RULE_TYPE)
    private String ruleType;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    @Schema(description = "耗时(ms)")
    @ExcelProperty("耗时(ms)")
    private Long costTime;
}