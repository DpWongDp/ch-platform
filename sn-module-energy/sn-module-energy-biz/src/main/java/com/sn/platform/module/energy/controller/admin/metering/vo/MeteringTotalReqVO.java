package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


/**
 * @author gxwc
 */
@Data
@Builder
@Schema(description = "能耗总量统计Request VO")
public class MeteringTotalReqVO {

    @Schema(description = "设备类型(1.电,2水,3气)")
    private Integer type;

    @Schema(description = "起始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}
