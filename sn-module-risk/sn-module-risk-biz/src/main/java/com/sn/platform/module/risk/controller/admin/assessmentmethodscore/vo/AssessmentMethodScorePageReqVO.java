package com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 风险评估方法分值分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessmentMethodScorePageReqVO extends PageParam {

    @Schema(description = "分值(可能性/暴露频率/严重度)")
    private BigDecimal score;

    @Schema(description = "事故发生可能性/暴露于危险环境的频繁程度/发生事故产生的后果")
    private String text;

    @Schema(description = "类型：可能性(L)/暴露频率(E)/严重度(C)", example = "2")
    private String type;

}
