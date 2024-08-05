package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 应急演练记录管理 Response VO")
@Data
@ToString(callSuper = true)
public class DrillLogsCountByProposalRespVO {
    @Schema(description = "总数")
    private int total;
    @Schema(description = "综合演练")
    private int compositeTotal;
    @Schema(description = "专项演练")
    private int specialTotal;
    @Schema(description = "现场处置")
    private int sceneTotal;

}
