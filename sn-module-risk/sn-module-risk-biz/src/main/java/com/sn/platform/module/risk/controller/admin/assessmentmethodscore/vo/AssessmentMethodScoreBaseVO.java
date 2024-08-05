package com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 风险评估方法分值 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class AssessmentMethodScoreBaseVO {

    @Schema(description = "分值(可能性/暴露频率/严重度)")
    private BigDecimal score;

    @Schema(description = "事故发生可能性/暴露于危险环境的频繁程度/发生事故产生的后果")
    private String text;

    @Schema(description = "类型：可能性(L)/暴露频率(E)/严重度(C)", example = "严重度")
    private String type;

}
