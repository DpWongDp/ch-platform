package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 产品、工艺能耗分析 Response VO")
@Data
@ToString(callSuper = true)
public class AnalysisIconFxYRespVO {

    @Schema(description = "name")
    private String name;

    @Schema(description = "time")
    private String time;

    @Schema(description = "desc")
    private String desc;

    @Schema(description = "物量类型")
    private Integer quantityType;

    @Schema(description = "工艺类型")
    private Integer processType;

    @Schema(description = "y")
    private BigDecimal value;

    @Schema(description = "同比")
    private BigDecimal yoy;

    @Schema(description = "基准值")
    private BigDecimal benchmark;

    @Schema(description = "距离")
    private BigDecimal distance;

}
