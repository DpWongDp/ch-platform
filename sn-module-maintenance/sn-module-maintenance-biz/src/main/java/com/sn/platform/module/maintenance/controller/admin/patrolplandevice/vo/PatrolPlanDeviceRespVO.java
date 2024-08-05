package com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 巡检关联设备 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolPlanDeviceRespVO extends PatrolPlanDeviceBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10409")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
