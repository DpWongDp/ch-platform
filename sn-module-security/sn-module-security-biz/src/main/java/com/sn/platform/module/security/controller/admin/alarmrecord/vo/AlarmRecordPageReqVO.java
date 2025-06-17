package com.sn.platform.module.security.controller.admin.alarmrecord.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 告警记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AlarmRecordPageReqVO extends PageParam {

    @Schema(description = "告警名称", example = "赵六")
    private String alarmName;

    @Schema(description = "告警等级,详见字典(alarm_rules_level)")
    private Integer alarmLevel;

    @Schema(description = "告警时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] alarmTime;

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
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] handleTime;

    @Schema(description = "处理人ID", example = "5121")
    private String handlerId;

    @Schema(description = "处理人名称", example = "芋艿")
    private String handlerName;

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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    
    @Schema(description = "耗时(ms)")
    private Long costTime;

    @Schema(description = "系统名称", example = "视频监控系统")
    private String categoryName;

    @Schema(description = "告警开始时间", example = "2025-06-14 11:51:04")
    private String startTime;

    @Schema(description = "告警结束时间", example = "2025-06-14 11:55:00")
    private String endTime;

    // 计算偏移量 - MyBatis会调用这个方法
    public int getOffset() {
        if (getPageNo() == null || getPageSize() == null) {
            return 0;
        }
        return (getPageNo() - 1) * getPageSize();
    }
}