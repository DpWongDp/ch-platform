package com.sn.platform.module.risk.controller.admin.riskinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/12/27
 */
@Schema(description = "管理后台 - 安全风险清单报表统计VO")
@Data
public class RiskInfoReportVO {

    @Schema(description = "类型, 1 风险范围 2 风险对象 3 风险清单")
    private Integer type;

    @Schema(description = "是否不可承受风险，0 否 1是")
    private Integer noRisk;

    @Schema(description = "风险等级，1 一级 2 二级 3 三级 4 四级 5 五级")
    private Integer riskLevel;

    @Schema(description = "风险范围类型")
    private Integer rangeType;

    @Schema(description = "安全风险因素")
    private String factorType;

    @Schema(description = "事故导致危害")
    private String detailHarm;
}
