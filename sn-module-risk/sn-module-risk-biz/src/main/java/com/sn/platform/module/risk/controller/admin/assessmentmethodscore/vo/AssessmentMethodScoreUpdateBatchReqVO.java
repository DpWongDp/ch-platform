package com.sn.platform.module.risk.controller.admin.assessmentmethodscore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 风险评估方法分值更新 Request VO")
@Data
@ToString(callSuper = true)
public class AssessmentMethodScoreUpdateBatchReqVO {

    @Schema(defaultValue = "评估方法类型")
    private String type;
    
    @Schema(defaultValue = "风险评估方法分值更新列表")
    private List<AssessmentMethodScoreUpdateReqVO> updateReqVOs;
}
