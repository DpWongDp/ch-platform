package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * 能源流向  Req VO
 *
 * @author 广西文船
 */
@Data
public class MeteringEnergyFlowReqVO {

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    @Schema(description = "类型")
    private Integer type;
}
