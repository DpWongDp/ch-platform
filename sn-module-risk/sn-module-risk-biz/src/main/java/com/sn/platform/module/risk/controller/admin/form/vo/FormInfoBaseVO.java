package com.sn.platform.module.risk.controller.admin.form.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险-检查 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class FormInfoBaseVO {

    @Schema(description = "编号")
    private String code;

    @Schema(description = "名称", example = "王五")
    private String name;

    @Schema(description = "类型(1作业/岗位隐患排查, 2设备隐患排查)", example = "1")
    private Integer type;

    @Schema(description = "适用设备类型", example = "2")
    private String deviceType;

    @Schema(description = "状态(1启用, 0禁用)")
    private Integer enabled;

    @Schema(description = "描述(200字)")
    private String description;

}
