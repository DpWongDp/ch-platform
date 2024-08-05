package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@ToString(callSuper = true)
public class WaterProportionDataRespVO {

    @Schema(description = "结果")
    private Map<String, List<BigDecimal>> chartdata;

    @Schema(description = "x")
    private List<String> xData;

}
