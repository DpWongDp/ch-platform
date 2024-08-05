package com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 巡检工单关联设备填写管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderDeitemsRespVO extends PatrolOrderDeitemsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21281")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
