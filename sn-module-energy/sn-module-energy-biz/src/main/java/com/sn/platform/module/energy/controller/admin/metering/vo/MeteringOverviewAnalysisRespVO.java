package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author gxwc
 */
@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@Builder
@ToString(callSuper = true)
public class MeteringOverviewAnalysisRespVO {

    @Schema(description = "能源类型")
    private Integer type;

    @Schema(description = "能耗日期直方图信息列表")
    private List<MeteringDeviceRespVO> list;

}
