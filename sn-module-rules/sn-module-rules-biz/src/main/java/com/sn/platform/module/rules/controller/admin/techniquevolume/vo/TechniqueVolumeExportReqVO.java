package com.sn.platform.module.rules.controller.admin.techniquevolume.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 生产工艺物量 Excel 导出 Request VO，参数和 TechniqueVolumePageReqVO 是一致的")
@Data
public class TechniqueVolumeExportReqVO {

    @Schema(description = "计划编号")
    private String planDetailCode;

    @Schema(description = "计划名称", example = "芋艿")
    private String planDetailName;

    @Schema(description = "物量名称")
    private String volume;

    @Schema(description = "物量单位")
    private String volumeUnit;

    @Schema(description = "物量类型", example = "2")
    private String volumeType;

    @Schema(description = "完成量/反馈量")
    private String feedbackVolumeTypeValue;

    @Schema(description = "剩余量")
    private String leftVolumeTypeValue;

    @Schema(description = "计划量")
    private String planVolumeTypeValue;

}
