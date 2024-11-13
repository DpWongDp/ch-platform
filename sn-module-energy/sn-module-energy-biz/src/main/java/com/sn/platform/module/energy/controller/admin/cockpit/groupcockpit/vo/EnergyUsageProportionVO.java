package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "能耗分析-园区用能占比返回值对象")
public class EnergyUsageProportionVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 5498479853818668555L;

    @Schema(description = "园区名称")
    private String parkName;

    @Schema(description = "能源用量")
    private BigDecimal usage;

    @Schema(description = "占比")
    private BigDecimal proportion;
}