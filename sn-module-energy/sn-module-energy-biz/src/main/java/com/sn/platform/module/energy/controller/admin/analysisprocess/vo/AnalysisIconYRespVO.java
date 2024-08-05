package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 产品、工艺能耗统计 Response VO")
@Data
@ToString(callSuper = true)
public class AnalysisIconYRespVO {

    @Schema(description = "x")
    private String name;

    @Schema(description = "y")
    private BigDecimal value;

}
