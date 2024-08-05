package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品、工艺能耗统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AnalysisProcessPageReqVO extends PageParam {

    @Schema(description = "计量时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] measureTime;

    @Schema(description = "物量类型", example = "2")
    private Integer quantityType;

    @Schema(description = "关联工艺", example = "1")
    private Integer processType;

    @Schema(description = "实际产量")
    private BigDecimal actualProduct;

    @Schema(description = "单位碳排放（tCO2e）")
    private BigDecimal unitCarbon;

    @Schema(description = "单位用电量")
    private BigDecimal unitElect;

    @Schema(description = "单位用水量")
    private BigDecimal unitWater;

    @Schema(description = "单位用气量")
    private BigDecimal unitGas;

    @Schema(description = "累计总费用")
    private BigDecimal totalFee;

    @Schema(description = "累计电费")
    private BigDecimal totalElectFee;

    @Schema(description = "累计水费")
    private BigDecimal totalWaterFee;

    @Schema(description = "累计气费")
    private BigDecimal totalGasFee;

    @Schema(description = "单位电费")
    private BigDecimal unitElectFee;

    @Schema(description = "		单位水费")
    private BigDecimal unitWaterFee;

    @Schema(description = "单位气费")
    private BigDecimal unitGasFee;

    @Schema(description = "累计碳排放（tCO2e）")
    private BigDecimal totalCarbon;

    @Schema(description = "累计用气量(m³)")
    private BigDecimal totalGas;

    @Schema(description = "累计用水量(t)")
    private BigDecimal totalWater;

    @Schema(description = "累计用电量(kwh)")
    private BigDecimal totalElect;

    @Schema(description = "工程名称", example = "王五")
    private String projectName;

    @Schema(description = "类型（1产品能耗统计 2产品能耗分析 3工艺能耗统计 4工艺能耗分析）", example = "1")
    @NotNull(message = "类型（1产品能耗统计 2产品能耗分析 3工艺能耗统计 4工艺能耗分析）不能为空")
    private Integer type;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;
}
