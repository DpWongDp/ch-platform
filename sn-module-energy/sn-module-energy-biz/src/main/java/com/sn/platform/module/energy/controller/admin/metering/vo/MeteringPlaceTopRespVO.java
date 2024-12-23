package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author kxc
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MeteringPlaceTopRespVO {

    private static final long serialVersionUID = -3918338637233545607L;

    @Schema(description = "地点名称")
    private String locationId;

    @Schema(description = "值")
    private BigDecimal value;
}
