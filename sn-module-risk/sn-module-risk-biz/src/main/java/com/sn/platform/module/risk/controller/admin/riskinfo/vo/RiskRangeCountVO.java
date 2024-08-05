package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险范围统计VO
 * @author LLD
 * @date 2023/12/21
 */
@Schema(description = "管理后台 - 风险范围统计VO")
@Data
public class RiskRangeCountVO {

    @Schema(description = "范围Id")
    private Long rangeId;

    @Schema(description = "范围版本")
    private Integer rangeVersion;

    @Schema(description = "范围名称")
    private String rangeName;

    @Schema(description = "范围清单总数")
    private Long total;
}
