package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 能耗概览 Req VO
 *
 * @author 广西文船
 */
@Data
public class MeteringOverviewReqDTO {

    @Schema(description = "日期类型(week/month/year)")
    private String dateType;

    @Schema(description = "能源类型(1.电,2.水,3.气)")
    private List<Integer> list;
}
