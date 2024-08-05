package com.sn.platform.module.risk.controller.admin.inspectplanjob.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 检查计划定时任务创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanJobCreateReqVO extends InspectPlanJobBaseVO {
    
    private LocalDateTime createTime;
}
