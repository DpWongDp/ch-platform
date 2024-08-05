package com.sn.platform.module.knowl.controller.admin.examineinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 培训考试计划更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ExamineInfoUpdateReqVO extends ExamineInfoBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "8181")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "考核人员Ids", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> userIds;

}
