package com.sn.platform.module.maintenance.api.repairorder.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RepairDeviceCountDTO {

    @Schema(description = "设备ID")
    private Long deviceId;

    @Schema(description = "维保数量")
    private Integer count;
}
