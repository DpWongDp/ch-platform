package com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳中和-充电/光伏更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonNeutralizeElectricityUpdateReqVO extends CarbonNeutralizeElectricityBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18622")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
