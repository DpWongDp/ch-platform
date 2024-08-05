package com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 能效目标管理 Response VO")
@Data
@ToString(callSuper = true)
public class EfficiencyConfigAnalysisRespVO  {

    @Schema(description = "实际产值（万元）")
    private BigDecimal actualValue;
    @Schema(description = "实际能耗")
    private BigDecimal actualPlanTotal;
    @Schema(description = "实际单耗")
    private BigDecimal actualplanUnitValue;
    @Schema(description = "实际单耗环比上月")
    private BigDecimal actualChainValue;
    @Schema(description = "实际单耗同比去年")
    private BigDecimal actualComparedValue;
    @Schema(description = "统计时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime statisticsTime;
    @Schema(description = "统计时间")
    private String convertTime;
    @Schema(description = "计划产值")
    private BigDecimal planValue;

    @Schema(description = "统计能源类型对象(energy_type)", example = "1")
    private Integer type;

    @Schema(description = "计划总能耗")
    private BigDecimal planTotal;
    @Schema(description = "计划单位能耗")
    private BigDecimal planUnitValue;
    @Schema(description = "能源类型")
    private String typeName;
    /**
     * 碳排因子
     */
    @Schema(description = "碳排因子")
    private BigDecimal carbonDioxide;
}
