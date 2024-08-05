package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class MeteringDeviceRegionRespVO {
    private List<MeteringDeviceRespVO> list;
    private Long totalResult;
    private Long total;
}
