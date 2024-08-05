package com.sn.platform.module.knowl.controller.admin.trainquestion.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 培训题库 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainQuestionRespVO extends TrainQuestionBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27251")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
