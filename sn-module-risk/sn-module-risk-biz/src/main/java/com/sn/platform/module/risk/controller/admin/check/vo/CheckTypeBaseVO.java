package com.sn.platform.module.risk.controller.admin.check.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险-检查类型 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class CheckTypeBaseVO {

    @Schema(description = "检查类型编码")
    private String code;

    @Schema(description = "名称", example = "赵六")
    private String name;

    @Schema(description = "签到(1需要, 0不需要)")
    private Boolean sign;

    @Schema(description = "描述(200字)")
    private String description;

}
