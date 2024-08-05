package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 获取风险对象的风险清单VO
 * @author LLD
 * @date 2023/11/22
 */
@Data
public class ObjectInfoReqVO {

    @Schema(description = "主键ID")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "风险对象id")
    private Long objectId;

    @Schema(description = "风险对象version")
    private Integer objectVersion;

    @Schema(description = "是否一键排序")
    private Boolean isSort;

    @Schema(description = "是否修改,0未修改 1已修改")
    private Integer updated;

    @Schema(description = "风险范围名称", example = "芋艿")
    private String rangeName;

    @Schema(description = "风险范围类型(1工艺、作业/岗位;2设备设施;3作业活动)", example = "2")
    private Integer rangeType;

    @Schema(description = "风险对象名称", example = "芋艿")
    private String objectName;

    @Schema(description = "安全风险因素", example = "2")
    private String factorType;

    @Schema(description = "事故导致危害")
    private String detailHarm;

    @Schema(description = "是否不可承受风险，0 否 1是")
    private Integer noRisk;

    @Schema(description = "风险等级，1 一级 2 二级 3 三级 4 四级 5 五级")
    private Integer riskLevel;

    @Schema(description = "部门ID ", example = "6970")
    private String deptId;
}
