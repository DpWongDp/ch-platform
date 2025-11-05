package com.sn.platform.module.security.api.personnelaccess.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 根据设备列表统计各类通行记录响应DTO对象
 * @date 2025/1/3
 */
@Data
@Accessors(chain = true)
public class ComeGoStatisticsRespDTO {
    @Schema(description = "访客出园人数")
    private Long visitorGo;

    @Schema(description = "内部人员出园人数")
    private Long insiderGo;

    @Schema(description = "今日总出入人数")
    private Long totalToday;

    @Schema(description = "访客入园人数")
    private Long visitorCome;

    @Schema(description = "内部人员入园人数")
    private Long insiderCome;

    @Schema(description = "黑名单人员入园人数")
    private Long blacklistCome;

    @Schema(description = "黑名单人员出园人数")
    private Long blacklistGo;

    @Schema(description = "本月总出入人数")
    private Long totalMonth;

    @Schema(description = "本年总出入人数")
    private Long totalYear;

    @Schema(description = "今日环比【访客，今天/昨天】")
    private Double visitorDayOnDayComparison;

    @Schema(description = "今日环比【园区普通员工，今天/昨天】")
    private Double personnelDayOnDayComparison;

    @Schema(description = "今日环比【员工+访客】")
    private Double dayOnDayComparison = 0.0;
    @Schema(description = "今日环比【员工+访客】")
    private Double comparison = 0.0;
    private Double todayComparison = 0.0;

    @Schema(description = "本月环比")
    private Double monthOnMonthComparison;

    @Schema(description = "本年环比")
    private Double yearOnYearComparison;

    public static ComeGoStatisticsRespDTO of() {
        return new ComeGoStatisticsRespDTO()
                .setVisitorGo(0L)
                .setInsiderGo(0L)
                .setTotalToday(0L)
                .setVisitorCome(0L)
                .setInsiderCome(0L)
                .setBlacklistCome(0L)
                .setBlacklistGo(0L)
                .setTotalMonth(0L)
                .setTotalYear(0L)
                .setVisitorDayOnDayComparison(0.0)
                .setPersonnelDayOnDayComparison(0.0)
                .setMonthOnMonthComparison(0.0)
                .setYearOnYearComparison(0.0)
                .setDayOnDayComparison(0.0)
                .setComparison(0.0)
                .setTodayComparison(0.0);
    }
}