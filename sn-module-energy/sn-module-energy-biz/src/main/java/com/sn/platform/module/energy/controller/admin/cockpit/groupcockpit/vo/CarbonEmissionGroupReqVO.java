package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;

@Schema(name = "碳排统计 全局入参继承类")
@Data
public class CarbonEmissionGroupReqVO extends EnergyGroupCountReqVO {
    
    @Serial
    private static final long serialVersionUID = 3377193039770258493L;

    @Schema(description = "碳排类型(1:碳排量 2:碳减排)")
    private Integer carbonEmissionType;
}