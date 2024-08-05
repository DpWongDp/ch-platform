package com.sn.platform.module.knowl.controller.admin.trainquestion.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 培训题库创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainQuestionCreateReqVO extends TrainQuestionBaseVO {

}
