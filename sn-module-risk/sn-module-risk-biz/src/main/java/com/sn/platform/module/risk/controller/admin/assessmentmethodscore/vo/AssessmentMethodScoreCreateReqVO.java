package com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 风险评估方法分值创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AssessmentMethodScoreCreateReqVO extends AssessmentMethodScoreBaseVO {

}
