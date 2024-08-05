package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 减排趋势统计 VO
 * @author LLD
 * @date 2024/5/23
 */
@Data
public class CarbonReduceTendencyCountVO {

    @Schema(description = "时间维度,本年则是1-12，本月1-31")
    private List<String> timeList;

    @Schema(description = "今年碳排值")
    private List<BigDecimal> thisYearList;

    @Schema(description = "去年碳排值")
    private List<BigDecimal> lastYearList;
}
