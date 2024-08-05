package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2024/1/16 14:22
 */
@Data
@ToString(callSuper = true)
public class MeteringCarbonTrendDataRespDTO {

    @Schema(description = "结果")
    private MeteringCarbonTrendDataYRespDTO data;

    @Schema(description = "x")
    private List<String> xData;
}
