package com.sn.platform.module.security.controller.admin.visitrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-到访统计
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeVisitRecordDayRespVO {

    @Schema(description = "今日到访数")
    private Long today;

    @Schema(description = "昨日到访数")
    private Long yesterday;

    @Schema(description = "环比")
    private BigDecimal ringRateToday;

    public static HomeVisitRecordDayRespVO of(){
        return HomeVisitRecordDayRespVO.builder()
                .today(0L)
                .yesterday(0L)
                .ringRateToday(BigDecimal.ZERO).build();
    }
}
