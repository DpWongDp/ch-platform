package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author kxc
 */
@Data
@Builder
@Schema(description = "区域总能耗 Response VO")
public class MeteringLocationRespVO {

    @Schema(description = "区域名称")
    private String name;

    @Schema(description = "区域id")
    private String locationId;

    @Schema(description = "能耗总量")
    private BigDecimal value;
}
