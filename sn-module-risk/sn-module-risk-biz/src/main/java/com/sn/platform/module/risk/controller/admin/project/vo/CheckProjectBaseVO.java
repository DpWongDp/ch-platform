package com.sn.platform.module.risk.controller.admin.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险-检查项目 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CheckProjectBaseVO {


    @Schema(description = "项目名称", example = "李四")
    private String name;

    @Schema(description = "隐患类型ID", example = "30520")
    private Long vulnerabilityTypeId;

    @Schema(description = "隐患类型名称", example = "赵六")
    private String vulnerabilityTypeName;

    @Schema(description = "达到标准(200字)")
    private String standard;

    @Schema(description = "检查依据(200字)")
    private String inspectBasis;

    @Schema(description = "隐患级别(0一般隐患 1严重隐患)")
    private Integer vulnerabilityLevel;

    @Schema(description = "重大隐患判断依据(200字)")
    private String judgingReference;

    @Schema(description = "检查结果选项1")
    private String checkbox1;

    @Schema(description = "检查结果选项2")
    private String checkbox2;

    @Schema(description = "检查结果选项3")
    private String checkbox3;

}
