package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;

@Schema(name = "碳排统计 单位能耗统计柱状图 全局入参继承类")
@Data
public class EnergyEmissionGroupCountReqVO extends EnergyGroupCountReqVO {
    
    @Serial
    private static final long serialVersionUID = 947648437270374789L;

    @Schema(description = "排放类型(1:用电 2:用水 3:碳排)")
    private Integer emissionType;
}