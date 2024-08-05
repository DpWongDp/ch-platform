package com.sn.platform.module.rules.controller.admin.rule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则设置更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RuleUpdateReqVO extends RuleBaseVO {
    
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9760")
    @NotNull(message = "主键ID不能为空")
    private String id;

}
