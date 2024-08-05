package com.sn.platform.module.risk.controller.admin.assessmentmethodlevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 风险评估方法 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AssessmentMethodLevelBaseVO {

    @Schema(description = "风险值(D=L*E*C)")
    private String value;

    @Schema(description = "危险程度")
    private String degree;

    @Schema(description = "风险程度")
    private String level;

    @Schema(description = "风险对应颜色(5:红, 4:橙, 3:黄, 2:绿, 1:蓝)")
    private String color;

}
