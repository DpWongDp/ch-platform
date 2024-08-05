package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 产品、工艺能耗统计 Response VO")
@Data
@ToString(callSuper = true)
public class AnalysisIconFxXYRespVO  implements Serializable {

    private static final long serialVersionUID = 5086199224596827797L;

    @Schema(description = "x")
    private String name;

    @Schema(description = "物量类型")
    private Integer quantityType;

    @Schema(description = "工艺类型")
    private Integer processType;

    @Schema(description = "工程名称")
    private String projectName;

    @Schema(description = "y")
    private BigDecimal electValue;

    @Schema(description = "y")
    private BigDecimal waterValue;

    @Schema(description = "y")
    private BigDecimal gasValue;

}
