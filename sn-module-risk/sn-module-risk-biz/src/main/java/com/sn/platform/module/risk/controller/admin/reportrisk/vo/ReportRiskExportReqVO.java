package com.sn.platform.module.risk.controller.admin.reportrisk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 评估报告与清单绑定 Excel 导出 Request VO，参数和 ReportRiskPageReqVO 是一致的")
@Data
public class ReportRiskExportReqVO {

    @Schema(description = "风险清单id", example = "25398")
    private Long riskId;

    @Schema(description = "风险清单版本")
    private Integer riskVersion;

    @Schema(description = "清单类型, 1 风险范围 2 风险对象 3 风险清单", example = "2")
    private Integer riskType;

    @Schema(description = "排序字段")
    private Integer indexSort;

}
