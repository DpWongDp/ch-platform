package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 充电桩系统-基础信息VO
 */
@Data
public class MeteringChargeBaseInformationVO {

    @Schema(description = "类型")
    private String type;

    @Schema(description = "功率")
    private Integer power;

    @Schema(description = "启用时间")
    private String time;

    @Schema(description = "充电桩总数")
    private Integer chargeTotal;

    @Schema(description = "电动车充电桩")
    private Integer electTotal;

    @Schema(description = "电瓶车充电桩")
    private Integer vehicleTotal;

}
