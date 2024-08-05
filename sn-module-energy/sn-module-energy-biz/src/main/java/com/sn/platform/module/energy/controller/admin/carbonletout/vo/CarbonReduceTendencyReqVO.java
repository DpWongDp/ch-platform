package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 减排趋势请求 VO
 * @author LLD
 * @date 2024/5/23
 */
@Data
public class CarbonReduceTendencyReqVO {

    @Schema(description = "中和交易类型,5 绿点 6 充电", example = "5")
    private Integer neutralizeTradingType;

    @Schema(description = "时间类型", example = "year:本年 month:本月 默认:month")
    private String dateType;
}
