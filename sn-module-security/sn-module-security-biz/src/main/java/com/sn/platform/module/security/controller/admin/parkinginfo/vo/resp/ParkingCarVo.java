package com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ParkingCarVo {

    @Schema(description = "停车场编号")
    private String parkCode;

    @Schema(description = "车辆进场数")
    private Integer inParkingCount;

    @Schema(description = "车辆出场数")
    private Integer outParkingCount;

    @Schema(description = "车辆在场数")
    private Integer currentParkingCount;
}
