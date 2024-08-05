package com.sn.platform.module.rules.controller.admin.eltable.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 规格引擎EL表达式 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ElTableRespVO extends ElTableBaseVO {
    
    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24104")
    private String id;

}
