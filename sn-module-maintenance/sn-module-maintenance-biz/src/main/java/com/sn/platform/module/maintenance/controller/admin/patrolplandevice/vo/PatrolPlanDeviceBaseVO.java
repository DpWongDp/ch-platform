package com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 巡检关联设备 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class PatrolPlanDeviceBaseVO {

    @Schema(description = "巡检计划id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4480")
    @NotNull(message = "巡检计划id不能为空")
    private String maintenancePlanId;

    @Schema(description = "设备id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1315")
    @NotNull(message = "设备id不能为空")
    private String deviceId;

}
