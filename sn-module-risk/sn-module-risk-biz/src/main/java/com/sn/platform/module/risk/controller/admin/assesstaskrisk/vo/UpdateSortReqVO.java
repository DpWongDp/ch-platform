package com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

/**
 * 更新排序的入参VO
 * @author LLD
 * @date 2023/12/6
 */
@Schema(description = "管理后台 - 更新排序的入参VO")
@Data
@ToString(callSuper = true)
public class UpdateSortReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18436")
    @NotNull(message = "主键ID不能为空")
    private Long id;

    @Schema(description = "排序字段")
    private Integer indexSort;

    @Schema(description = "描述(200个字)")
    private String description;
}
