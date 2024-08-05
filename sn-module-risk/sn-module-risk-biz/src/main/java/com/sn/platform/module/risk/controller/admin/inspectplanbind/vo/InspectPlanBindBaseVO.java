package com.sn.platform.module.risk.controller.admin.inspectplanbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 安全检查计划&检查项目关系 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class InspectPlanBindBaseVO {

    @Schema(description = "检查计划ID(risk_inspect_plan.id)", example = "15395")
    private Long planId;

    @Schema(description = "检查计划名称", example = "张三")
    private String planName;

    @Schema(description = "检查项目ID(risk_check_project.id)", example = "9993")
    private Long projectId;

    @Schema(description = "检查项目名称", example = "赵六")
    private String projectName;
    // /**
    //  * 隐患级别
    //  */
    // @Schema(description = "隐患级别(0一般隐患 1严重隐患)", example = "1")
    // private Integer vulnerabilityLevel;
    
    @Schema(description = "隐患类型", example = "1")
    private Long vulnerabilityTypeId;
    
    @Schema(description = "隐患类型", example = "1")
    private String vulnerabilityTypeName;

    // @Schema(description = "达到标准(200字)")
    // private String standard;
    //
    // @Schema(description = "检查依据(200字)")
    // private String inspectBasis;
    //
    // @Schema(description = "检查结果(1合格, 0不合格)")
    // private Integer inspectResult;
    //
    // @Schema(description = "隐患问题描述(200字)", example = "随便")
    // private String description;
    //
    // @Schema(description = "整改前照片(url,json数组: ['url1', 'url2'], 空为:null or [])")
    // private String beforeReform;

}
