package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class WaterProportionRespVO {

    @Schema(description = "结果")
    private WaterProportionDataRespVO data;

}
