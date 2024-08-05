package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 产品、工艺能分析 Response VO")
@Data
@ToString(callSuper = true)
public class AnalysisFxProductEnergyRespVO {

    @Schema(description = "title（单位用电）")
    private String title;

    @Schema(description = "数据内容", example = "1")
    private List<AnalysisIconFxYRespVO> data;

}
