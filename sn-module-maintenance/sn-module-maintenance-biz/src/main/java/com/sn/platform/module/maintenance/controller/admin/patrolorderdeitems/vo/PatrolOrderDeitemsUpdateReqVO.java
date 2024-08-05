package com.sn.platform.module.maintenance.controller.admin.patrolorderdeitems.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 巡检工单关联设备填写管理更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderDeitemsUpdateReqVO extends PatrolOrderDeitemsBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21281")
    @NotNull(message = "主键不能为空")
    private Long id;

}
