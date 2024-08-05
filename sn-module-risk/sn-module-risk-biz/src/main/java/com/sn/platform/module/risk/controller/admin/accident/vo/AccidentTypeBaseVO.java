package com.sn.platform.module.risk.controller.admin.accident.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 安全风险管理-事故类型 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AccidentTypeBaseVO {

    @Schema(description = "事故类型编号")
    private String code;

    @Schema(description = "事故类型名称", example = "芋艿")
    private String name;

    @Schema(description = "事故发生应急处理措施(200字)")
    private String measure;

}
