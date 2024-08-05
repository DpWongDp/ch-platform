package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class MeteringEnergyOverviewRespDTO {

    @Schema(description = "结果")
    private List<MeteringEnergyOverviewDataRespDTO> data;

}
