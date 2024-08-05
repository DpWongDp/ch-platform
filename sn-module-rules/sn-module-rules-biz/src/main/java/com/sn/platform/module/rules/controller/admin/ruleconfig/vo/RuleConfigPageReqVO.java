package com.sn.platform.module.rules.controller.admin.ruleconfig.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 告警规则配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RuleConfigPageReqVO extends PageParam {

    @Schema(description = "告警规则编号")
    private String configCode;

    @Schema(description = "工程编号")
    private String code;

    @Schema(description = "工程名称", example = "赵六")
    private String name;

    @Schema(description = "工程种类")
    private String projectCategoryCode;

    @Schema(description = "计划编号")
    private String planDetailCode;

    @Schema(description = "计划名称", example = "李四")
    private String planDetailName;

    @Schema(description = "关联工序")
    private String projectTechnology;

    @Schema(description = "关联设备id（单个）", example = "24088")
    private String correlationDeviceId;

    @Schema(description = "关联设备名称", example = "赵六")
    private String correlationDeviceName;

    @Schema(description = "计划开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "计划完成日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "实际开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] respStartTime;

    @Schema(description = "实际完成日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] respEndTime;

    @Schema(description = "启用状态(0禁用,1启用,默认0)")
    private Integer enabled;

}
