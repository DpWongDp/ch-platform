package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 能源实时数据 VO
 *
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class EnergyRealTimeVO {

    @Schema(description = "水电表数据")
    private String total;

    @Schema(description = "水电表所在楼层")
    private String locationName;

    @Schema(description = "时间")
    private String createTime;

    @Schema(description = "水电表所在区域")
    private String parentLocationName;

    @Schema(description = "设备编号")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;
}
