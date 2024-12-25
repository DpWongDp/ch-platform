package com.sn.platform.module.building.controller.admin.checkplan.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 盘点计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CheckPlanPageReqVO extends PageParam {

    @Schema(description = "计划名称", example = "王五")
    private String planName;

    @Schema(description = "cron表达式")
    private String cronString;

    @Schema(description = "有效开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] periodStartTime;

    @Schema(description = "有效结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] periodEndTime;

    @Schema(description = "检查周期(property_cycle_type)")
    private Long patrolCycle;

    @Schema(description = "有限时长")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] periodOrderTime;

    @Schema(description = "生成时长")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Integer[] produceOrderTime;

    @Schema(description = "状态", example = "2")
    private Long status;

    @Schema(description = "是否自动派单(0:未选执行人。1:已选执行人)", example = "1")
    private Long patrolStatus;

    @Schema(description = "执行人", example = "14469")
    private Long planUserId;

    @Schema(description = "周期值")
    private Integer cycleValue;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}