package com.sn.platform.module.rules.controller.admin.rule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 规则设置 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RuleRespVO extends RuleBaseVO {
    
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9760")
    private String id;
    
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    
}
