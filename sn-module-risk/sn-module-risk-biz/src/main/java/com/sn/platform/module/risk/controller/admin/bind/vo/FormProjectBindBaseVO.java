package com.sn.platform.module.risk.controller.admin.bind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险-项目检查表&检查项目关系 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class FormProjectBindBaseVO {

    @Schema(description = "检查表ID", example = "6386")
    private Long infoId;

    @Schema(description = "检查项目ID(_risk_check_project.id)", example = "28235")
    private Long itemId;

}
