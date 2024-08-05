package com.sn.platform.module.rules.controller.admin.scriptnodetable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规则引擎脚本节点 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScriptNodeTableRespVO extends ScriptNodeTableBaseVO {
    
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13836")
    private String id;

}
