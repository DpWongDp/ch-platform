package com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 风险评估方法 Excel 导出 Request VO，参数和 AssessmentMethodLevelPageReqVO 是一致的")
@Data
public class AssessmentMethodLevelExportReqVO {

    @Schema(description = "风险值(D=L*E*C)")
    private String value;

    @Schema(description = "危险程度")
    private String degree;

    @Schema(description = "风险程度")
    private String level;

    @Schema(description = "风险对应颜色")
    private String color;

}
