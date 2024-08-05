package com.sn.platform.module.knowl.controller.admin.examineinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 培训考试计划创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ExamineInfoCreateReqVO extends ExamineInfoBaseVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "考核人员Ids", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> userIds;
}
