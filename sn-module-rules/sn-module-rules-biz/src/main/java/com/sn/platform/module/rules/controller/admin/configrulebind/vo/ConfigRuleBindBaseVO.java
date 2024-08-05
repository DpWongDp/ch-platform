package com.sn.platform.module.rules.controller.admin.configrulebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 规则配置和规则参数关系 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ConfigRuleBindBaseVO {

    @Schema(description = "告警规则配置 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9804")
    @NotNull(message = "告警规则配置 ID不能为空")
    private String configId;

    @Schema(description = "告警规则配置名称", example = "赵六")
    private String configName;

    @Schema(description = "规则参数 ID", example = "19197")
    private String ruleId;

    @Schema(description = "规则参数名称", example = "李四")
    private String ruleName;

}
