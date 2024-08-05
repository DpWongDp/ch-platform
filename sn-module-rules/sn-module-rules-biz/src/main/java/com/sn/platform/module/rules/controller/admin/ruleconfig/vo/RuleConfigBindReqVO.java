package com.sn.platform.module.rules.controller.admin.ruleconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

/**
 * <h1>规则配置参数请求 VO</h1>
 * @author laona
 * @since 2024/3/20
 */
@Schema(description = "管理后台 - 规则配置参数请求 Request VO")
@Data
@ToString(callSuper = true)
public class RuleConfigBindReqVO implements Serializable {
    
    @Schema(description = "规则配置数据 ID")
    @NotBlank(message = "configId 不能为空")
    private String configId;
    
    @Schema(description = "规则配置数据名称")
    private String configName;
    
    @Schema(description = "规则参数数据")
    @NotEmpty(message = "规则参数[ruleParams]不能为空")
    private List<RuleParam> ruleParams;
    
    /**
     * 规则参数相关配置
     */
    @Schema(description = "规则参数相关配置")
    @Data
    @ToString(callSuper = true)
    public static class RuleParam {
        
        @Schema(description = "规则参数 ID")
        @NotBlank(message = "ruleId 不能为空")
        private String ruleId;
        
        @Schema(description = "规则参数名称")
        private String ruleName;
    }
}
