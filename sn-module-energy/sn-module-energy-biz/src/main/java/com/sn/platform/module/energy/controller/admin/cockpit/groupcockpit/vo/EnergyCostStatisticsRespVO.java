package com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "能耗分析-用能成本统计返回值对象")
public class EnergyCostStatisticsRespVO implements Serializable {

    @Serial
    private static final long serialVersionUID = -3675603532444419250L;

    @Schema(description = "园区名称")
    private String parkName;

    @Schema(description = "园区用能成本")
    private BigDecimal parkEnergyCost;

    @Schema(description = "租户ID")
    private Long tenantId;
}
