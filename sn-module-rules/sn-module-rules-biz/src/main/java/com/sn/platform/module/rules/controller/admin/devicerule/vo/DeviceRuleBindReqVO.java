package com.sn.platform.module.rules.controller.admin.devicerule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

/**
 * <h1>设备规则绑定关系VO</h1>
 * @author laona
 * @since 2024-07-25
 */
@Schema(description = "设备规则绑定关系VO")
@Data
public class DeviceRuleBindReqVO implements Serializable {
    private static final long serialVersionUID = -8679114071422101451L;
    
    @Schema(description = "设备规则ID")
    @NotBlank(message = "deviceRuleId 不能为空")
    private Long deviceRuleId;
    
    @Schema(description = "设备规则名称")
    @NotBlank(message = "deviceRuleName 不能为空")
    private String deviceRuleName;
    
    @Schema(description = "设备规则数据")
    @NotEmpty(message = "设备规则[ruleParams]不能为空")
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
