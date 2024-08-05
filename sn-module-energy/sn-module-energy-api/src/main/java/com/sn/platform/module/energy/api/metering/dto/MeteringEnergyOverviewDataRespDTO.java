package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class MeteringEnergyOverviewDataRespDTO {

    @Schema(description = "23.4")
    private String value;

    @Schema(description = "万吨")
    private String unit;

    @Schema(description = "年用电量kWh")
    private String name;

}
