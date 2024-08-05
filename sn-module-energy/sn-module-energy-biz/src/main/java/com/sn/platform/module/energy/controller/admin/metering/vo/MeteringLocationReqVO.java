package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author gxwc
 */

@Data
@Builder
@Schema(description = "区域总能耗 Request VO")
public class MeteringLocationReqVO {

    @Schema(description = "区域id集合")
    private List<Long> locationIdList;

    @Schema(description = "能源类型(1.电,2.水,3.气)")
    private Integer type;

    @Schema(description = "起始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}
