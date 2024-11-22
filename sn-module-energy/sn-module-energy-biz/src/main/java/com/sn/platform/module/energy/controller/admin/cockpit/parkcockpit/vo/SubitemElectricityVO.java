package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@Schema(description = "园区侧-能效驾驶舱-分项用电")
public class SubitemElectricityVO {

    @Schema(description = "分项用电名称")
    private String name;

    @Schema(description = "分项用电值")
    private BigDecimal value;
}
