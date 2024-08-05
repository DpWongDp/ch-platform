package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 充电桩系统-充电桩系统-设备监测请求VO
 */
@Data
public class MeteringEquipmentMonitoringVO {

    @Schema(description = "设备编码")
    private String deviceName;

    @Schema(description = "设备Code")
    private String deviceCode;

    @Schema(description = "设备状态（online在线、offline离线、fault故障）")
    private String state;

    @Schema(description = "充电桩类型（productCode（电动车ELECTRIC_VEHICLES  电瓶车ELECTRIC_SCOOTER ））")
    private String productCode;

}
