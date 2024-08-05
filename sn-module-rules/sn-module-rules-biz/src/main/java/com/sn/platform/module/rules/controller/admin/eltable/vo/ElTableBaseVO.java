package com.sn.platform.module.rules.controller.admin.eltable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 规格引擎EL表达式 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ElTableBaseVO {
    
    @Schema(description = "应用名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "应用名称不能为空")
    private String applicationName;

    @Schema(description = "链路名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "链路名称不能为空")
    private String chainName;

    @Schema(description = "EL表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "EL表达式不能为空")
    private String elData;

}
