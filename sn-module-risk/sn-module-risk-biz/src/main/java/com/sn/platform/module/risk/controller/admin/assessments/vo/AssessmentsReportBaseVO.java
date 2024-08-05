package com.sn.platform.module.risk.controller.admin.assessments.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险研判库报告 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AssessmentsReportBaseVO {

    @Schema(description = "名称", example = "王五")
    private String name;

    @Schema(description = "隐患排查治理-隐患数", example = "18329")
    private String vulnerabilityCount;

    @Schema(description = "隐患排查治理-隐患状态统计")
    private String vulnerabilityState;

    @Schema(description = "隐患排查治理-隐患类型", example = "1")
    private String vulnerabilityType;

    @Schema(description = "隐患排查治理-本月隐患趋势")
    private String vulnerabilityTrend;

    @Schema(description = "隐患排查治理-隐患发生频率")
    private String vulnerabilityFrequent;

    @Schema(description = "隐患排查治理-隐患责任部门TOP10")
    private String vulnerabilityTop;

    @Schema(description = "隐患排查治理-部门整改效率TOP10")
    private String vulnerabilityReformTop;

    @Schema(description = "风险辨识评估-本年度辨识范围及对象", example = "21579")
    private String riskInfoCount;

    @Schema(description = "风险辨识评估-风险等级分布", example = "16401")
    private String riskLevelCount;

    @Schema(description = "风险辨识评估-安全风险因素", example = "11268")
    private String riskFactorCount;

    @Schema(description = "风险辨识评估-可能导致事故或未改类型TOP10", example = "4038")
    private String riskAccidentTypeCount;

    @Schema(description = "风险辨识评估-可能导致事故或未改类型TOP10", example = "29811")
    private String riskOperationStationCount;

    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
