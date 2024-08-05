package com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳中和-充电/光伏 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonNeutralizeElectricityRespVO extends CarbonNeutralizeElectricityBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18622")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
