package com.sn.platform.module.cockpit.controller.admin.bim.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 报警统计 VO
 * @author LLD
 * @date 2024/12/5
 */
@Data
public class AlarmStatisticsVO {

    @Schema(description = "报警记录总数")
    private Integer total;

    @Schema(description = "当天报警记录")
    private Integer currentDay;

    @Schema(description = "本月报警记录")
    private Integer currentMonth;

    @Schema(description = "上月报警记录")
    private Integer lastMonth;

    @Schema(description = "本周报警记录")
    private Integer curentWeek;
}
