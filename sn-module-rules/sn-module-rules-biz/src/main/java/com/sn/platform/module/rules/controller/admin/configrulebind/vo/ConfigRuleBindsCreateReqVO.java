package com.sn.platform.module.rules.controller.admin.configrulebind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <h1>配置绑定</h1>
 * @author laona
 * @since 2024/4/26
 */
@Data
public class ConfigRuleBindsCreateReqVO implements Serializable {
    
    @Schema(description = "告警规则配置 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9804")
    @NotNull(message = "告警规则配置 ID不能为空")
    private String configId;
    
    @Schema(description = "告警规则配置名称", example = "赵六")
    private String configName;
    
    @Schema(description = "告警规则参数列表")
    List<RulesVO> rules;
    
    @Data
    public static class RulesVO implements Serializable {
        
        @Schema(description = "规则参数 ID", example = "19197")
        private String ruleId;
        
        @Schema(description = "规则参数名称", example = "李四")
        private String ruleName;
    }
}
