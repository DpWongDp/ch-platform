package com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 风险评估方法分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessmentMethodLevelPageReqVO extends PageParam {

    @Schema(description = "风险值(D=L*E*C)")
    private String value;

    @Schema(description = "危险程度")
    private String degree;

    @Schema(description = "风险程度")
    private String level;

    @Schema(description = "风险对应颜色")
    private String color;

}
