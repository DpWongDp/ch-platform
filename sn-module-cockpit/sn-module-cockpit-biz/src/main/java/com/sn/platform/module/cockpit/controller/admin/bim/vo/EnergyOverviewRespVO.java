package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString(callSuper = true)
public class EnergyOverviewRespVO {

    @Schema(description = "结果")
    private List<EnergyOverviewDataRespVO> data;

}
