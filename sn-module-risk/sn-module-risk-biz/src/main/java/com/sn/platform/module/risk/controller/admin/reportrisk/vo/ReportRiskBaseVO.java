package com.sn.platform.module.risk.controller.admin.reportrisk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 评估报告与清单绑定 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ReportRiskBaseVO {

    @Schema(description = "报告id", example = "25398")
    private Long reportId;

    @Schema(description = "风险清单id", example = "25398")
    private Long riskId;

    @Schema(description = "风险清单版本")
    private Integer riskVersion;

    @Schema(description = "清单类型, 1 风险范围 2 风险对象 3 风险清单", example = "2")
    private Integer riskType;

    @Schema(description = "排序字段")
    private Integer indexSort;

    @Schema(description = "是否修改，0 未修改 1 已修改")
    private Integer updated;

    @Schema(description = "是否为基础数据，0 否 1 是")
    private Integer basics;

    @Schema(description = "描述(200个字)")
    private String description;

}
