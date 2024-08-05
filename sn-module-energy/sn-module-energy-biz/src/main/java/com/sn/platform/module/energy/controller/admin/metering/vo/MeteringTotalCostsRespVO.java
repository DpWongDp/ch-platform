package com.sn.platform.module.energy.controller.admin.metering.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author gxwc
 */
@Data
@Builder
@Schema(description = "能源总费用Response VO")
public class MeteringTotalCostsRespVO {

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "总费用")
    private BigDecimal totalCost;
}
