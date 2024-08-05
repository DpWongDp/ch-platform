package com.sn.platform.module.risk.controller.admin.inspectplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;
import java.util.Collection;

@Schema(description = "管理后台 - 安全检查计划创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanCreateReqVO extends InspectPlanBaseVO {

    @Schema(description = "检查项目ID列表(不能重复)", example = "[1, 2, 4]")
    @NotEmpty(message = "检查项目ID列表")
    Collection<Long> projectIds;
    
    @Schema(description = "执行时间")
    @DateTimeFormat(pattern = "HH:mm:ss")
    private LocalTime executeTime;
    
}
