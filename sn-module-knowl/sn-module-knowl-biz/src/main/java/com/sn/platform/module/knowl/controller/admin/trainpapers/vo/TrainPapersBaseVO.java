package com.sn.platform.module.knowl.controller.admin.trainpapers.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * 培训试卷 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TrainPapersBaseVO {

    @Schema(description = "试卷名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "试卷名称不能为空")
    private String name;

    @Schema(description = "试卷类型(knowl_papers_type)", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "试卷类型(knowl_papers_type)不能为空")
    private Integer type;

    @Schema(description = "总分", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总分不能为空")
    private Integer total;

    @Schema(description = "启停状态(flow_status)，0停用 1启用")
    private Integer state;

    @Schema(description = "合格分", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "合格分不能为空")
    private Integer passTotal;

    @Schema(description = "题目内容json字符串")
    private Map<String, Object> content;

}
