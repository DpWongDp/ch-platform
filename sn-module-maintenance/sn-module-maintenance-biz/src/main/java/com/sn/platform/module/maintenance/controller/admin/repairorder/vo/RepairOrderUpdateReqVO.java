package com.sn.platform.module.maintenance.controller.admin.repairorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 报修工单管理更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class RepairOrderUpdateReqVO extends RepairOrderBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20462")
    @NotNull(message = "主键不能为空")
    private Long id;
    @Schema(description = "bpm任务编号", example = "16995")
    private String procTaskId;

}
