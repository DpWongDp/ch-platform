package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 风险评估任务-风险清单 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AssessTaskRiskBaseVO {

    @Schema(description = "风险评估任务id", example = "18725")
    @NotNull(message = "风险评估任务id不能为空")
    private Long assessTaskId;

    @Schema(description = "风险清单id", example = "23987")
    @NotNull(message = "风险清单id不能为空")
    private Long riskId;

    @Schema(description = "风险清单版本")
    @NotNull(message = "风险清单版本不能为空")
    private Integer riskVersion;

    @Schema(description = "风险清单类型，1风险范围 2风险对象 3风险清单")
    private Integer riskType;

    @Schema(description = "发派人id")
    @NotNull(message = "发派人id不能为空")
    private Long dispatcherId;

    @Schema(description = "发派人名称")
    @NotEmpty(message = "发派人名称不能为空")
    private String dispatcherName;

    @Schema(description = "流程id", example = "30282")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "描述(200个字)")
    private String description;

    @Schema(description = "是否修改，0 未修改 1 已修改")
    private Integer updated;

    @Schema(description = "是否为基础数据，0 否 1 是")
    private Integer basics;

    @Schema(description = "排序字段")
    private Integer indexSort;
}
