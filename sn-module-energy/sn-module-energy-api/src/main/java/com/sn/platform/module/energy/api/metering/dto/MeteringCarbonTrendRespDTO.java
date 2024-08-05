package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class MeteringCarbonTrendRespDTO {

    @Schema(description = "结果")
    private MeteringCarbonTrendDataRespDTO data;

}
