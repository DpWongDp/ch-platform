package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author gxwc
 */
@Schema(description = "管理后台 - 碳排量分析统计 Request VO")
@Data
@ToString(callSuper = true)
public class MeteringCarbonAnalysisRespVO {

    @Schema(description = "累计碳排量")
    private BigDecimal carbonTotal;

    @Schema(description = "累计碳减排量")
    private BigDecimal reductionTotal;

    @Schema(description = "等效植树")
    private BigDecimal  treeTotal;

//    @Schema(description = "图表列表")
//    private List<MeteringOverviewAnalysisRespVO> results;

    @Schema(description = "碳排量列表")
    private List<MeteringDeviceRespVO> carbonList;

    @Schema(description = "碳减排量列表")
    private List<MeteringDeviceRespVO> reductionList;
}
