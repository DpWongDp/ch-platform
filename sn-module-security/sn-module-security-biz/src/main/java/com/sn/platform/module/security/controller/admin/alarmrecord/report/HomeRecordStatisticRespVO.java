package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @description: 首页-告警数量统计响应类
 * @author 鱼丝
 * @date 2024/12/26
 * @version 1.0
 */
@Data
@Builder
public class HomeRecordStatisticRespVO {

    @Schema(description = "今天告警总数")
    private BigDecimal totalToday;

    @Schema(description = "昨天告警总数")
    private BigDecimal totalYesterday;

    @Schema(description = "环比")
    private BigDecimal ringRateToday;

    public static HomeRecordStatisticRespVO of(){
        return HomeRecordStatisticRespVO.builder()
                .totalToday(BigDecimal.ZERO)
                .totalYesterday(BigDecimal.ZERO)
                .ringRateToday(BigDecimal.ZERO).build();
    }
}
