package com.sn.platform.module.maintenance.controller.admin.patrolstandarditems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 维保标准关联项目表(保养,巡检) Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PatrolStandardItemsBaseVO {

    @Schema(description = "巡检项目标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotNull(message = "巡检项目标题不能为空")
    private String emergencyProjectName;

    @Schema(description = "巡检标准id", example = "16350")
    private Long templateId;

    @Schema(description = "答案C")
    private String column3;

    @Schema(description = "答案D")
    private String column4;

    @Schema(description = "答案E")
    private String column5;

    @Schema(description = "答案A")
    private String column1;

    @Schema(description = "答案B")
    private String column2;

}
