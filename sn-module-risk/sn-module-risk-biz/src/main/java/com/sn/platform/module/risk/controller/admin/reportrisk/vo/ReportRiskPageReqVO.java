package com.sn.platform.module.risk.controller.admin.reportrisk.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 评估报告与清单绑定分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ReportRiskPageReqVO extends PageParam {

    @Schema(description = "报告id", example = "25398")
    private Long reportId;

    @Schema(description = "类型, 1 风险范围 2 风险对象 3 风险清单", example = "2")
    private Integer type;

    @Schema(description = "风险范围id", example = "24608")
    private Long rangeId;

    @Schema(description = "风险范围版本")
    private Integer rangeVersion;

    @Schema(description = "风险范围名称", example = "芋艿")
    private String rangeName;

    @Schema(description = "风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)", example = "2")
    private Integer rangeType;

    @Schema(description = "风险对象名称", example = "芋艿")
    private String objectName;

    @Schema(description = "部门Id")
    private String deptId;

    @Schema(description = "安全风险因素", example = "2")
    private String factorType;

    @Schema(description = "事故导致危害")
    private String detailHarm;

    @Schema(description = "事故导致原因")
    private String detailCause;

    @Schema(description = "依据文件条款")
    private String detailClause;

    @Schema(description = "风险等级，1 一级 2 二级 3 三级 4 四级 5 五级")
    private Integer riskLevel;

    @Schema(description = "是否不可承受风险，0 否 1是")
    private Integer noRisk;

    @Schema(description = "排序字段")
    private Integer indexSort;

    @Schema(description = "是否一键排序")
    private Boolean isSort;

    @Schema(description = "是否已修改，0 未修改 1已修改")
    private Integer reportUpdated;

}
