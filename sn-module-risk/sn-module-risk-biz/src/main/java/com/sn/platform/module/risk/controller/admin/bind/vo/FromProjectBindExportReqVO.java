package com.sn.platform.module.risk.controller.admin.bind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 风险-项目检查表&检查项目关系 Excel 导出 Request VO，参数和 FormProjectBindPageReqVO 是一致的")
@Data
public class FromProjectBindExportReqVO {

    @Schema(description = "检查表ID", example = "6386")
    private Long infoId;

    @Schema(description = "检查项目ID(_risk_check_project.id)", example = "28235")
    private Long itemId;

}
