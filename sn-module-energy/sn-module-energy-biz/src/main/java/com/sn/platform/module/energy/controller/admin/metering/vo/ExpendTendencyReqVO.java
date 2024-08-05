package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 能耗趋势请求 VO
 * @author LLD
 * @date 2024/5/23
 */
@Data
public class ExpendTendencyReqVO {

    @Schema(description = "能源类型，对应字典energy_type", example = "5")
    private Integer energyType;

    @Schema(description = "时间类型", example = "year:本年 month:本月 默认:month")
    private String dateType;

    @Schema(description = "区域ID")
    private Long locationId;
}
