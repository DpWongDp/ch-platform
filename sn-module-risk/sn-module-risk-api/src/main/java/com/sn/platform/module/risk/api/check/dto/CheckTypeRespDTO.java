package com.sn.platform.module.risk.api.check.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author LLD
 * @date 2024/4/23
 */
@Schema(description = "管理后台 - 风险-检查类型 Response VO")
@Data
@ToString(callSuper = true)
public class CheckTypeRespDTO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13888")
    private Long id;

    @Schema(description = "检查类型编码")
    private String code;

    @Schema(description = "名称", example = "赵六")
    private String name;

    @Schema(description = "签到(1需要, 0不需要)")
    private Boolean sign;

    @Schema(description = "描述(200字)")
    private String description;
}
