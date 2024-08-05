package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2024/1/16 14:22
 */
@Data
@ToString(callSuper = true)
public class MeteringCommonRankResDTO {

    @Schema(description = "结果")
    private MeteringCommonProportionDataRespDTO data;

}
