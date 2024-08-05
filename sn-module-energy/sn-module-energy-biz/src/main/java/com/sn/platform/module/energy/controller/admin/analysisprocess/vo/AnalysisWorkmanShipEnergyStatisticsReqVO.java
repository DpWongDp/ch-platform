package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品、工艺能耗统计 Response VO")
@Data
@ToString(callSuper = true)
public class AnalysisWorkmanShipEnergyStatisticsReqVO {

    @Schema(description = "计量时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] measureTime;

    @Schema(description = "工程名称", example = "王五")
    private String projectName;

    @Schema(description = "工艺类型", example = "王五")
    private Integer processType;

    @Schema(description = "统计周期(统计周期(month(1)/week(0)/year(2)/day(0)))", example = "统计周期(month(1)/week(0)/year(2)/day(0))", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "统计周期不能为空")
    private Integer dataType;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;
}
