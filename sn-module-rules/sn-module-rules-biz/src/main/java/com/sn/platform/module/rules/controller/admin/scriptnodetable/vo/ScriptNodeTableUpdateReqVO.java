package com.sn.platform.module.rules.controller.admin.scriptnodetable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则引擎脚本节点更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScriptNodeTableUpdateReqVO extends ScriptNodeTableBaseVO {
    
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13836")
    @NotNull(message = "主键ID不能为空")
    private String id;

}
