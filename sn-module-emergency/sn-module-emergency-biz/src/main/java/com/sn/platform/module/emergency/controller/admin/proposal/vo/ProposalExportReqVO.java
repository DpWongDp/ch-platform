package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 应急预案管理 Excel 导出 Request VO，参数和 ProposalPageReqVO 是一致的")
@Data
public class ProposalExportReqVO {
    @Schema(description = "预案id", example = "26010")
    private Long id;
}
