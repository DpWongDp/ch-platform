package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@ToString(callSuper = true)
public class MeteringCommonProportionDataRespDTO {

    @Schema(description = "结果")
    private Map<String, List<BigDecimal>> chartdata;

    @Schema(description = "x")
    private List<String> xData;

}
