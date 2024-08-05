package com.sn.platform.module.knowl.controller.admin.examineuserbind.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author LLD
 * @date 2023/10/25
 */
@Schema(description = "管理后台 - 考试用户绑定创建 Request DTO")
@Data
@EqualsAndHashCode
@ToString(callSuper = true)
public class ExamineUserBindCreateReqDTO {

    @Schema(description = "考试计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "80")
    @NotNull(message = "考试计划id不能为空")
    private Long examineInfoId;

    @Schema(description = "试卷id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28014")
    @NotNull(message = "试卷id不能为空")
    private Long papersId;

    @Schema(description = "考核人员Ids", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> userIds;
}
