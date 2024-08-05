package com.sn.platform.module.risk.controller.admin.inspectplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalTime;
import java.util.List;

@Schema(description = "管理后台 - 安全检查计划更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanUpdateReqVO extends InspectPlanBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21055")
    @NotNull(message = "主键ID不能为空")
    private Long id;

    @Schema(description = "检查项目ID列表", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1, 2, 3]")
    @NotEmpty(message = "检查项目ID列表")
    private List<Long> projectIds;
    
    @Schema(description = "执行时间")
    private LocalTime executeTime;
}
