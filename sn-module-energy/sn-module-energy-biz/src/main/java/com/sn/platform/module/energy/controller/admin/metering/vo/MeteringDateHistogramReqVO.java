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
@Schema(description = "总能耗日期直方图 Request VO")
public class MeteringDateHistogramReqVO {

    @Schema(description = "能源类型(1.电,2.水,3.气)")
    private Integer type;

    @Schema(description = "日期类型（year/month/week/day/hour）", example = "week")
    private String dateType;

    @Schema(description = "起始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

}
