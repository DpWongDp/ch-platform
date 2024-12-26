package com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-报事报修统计 响应对象
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeRepairDayCountRespVO {

    @Schema(description = "今日报事报修总数")
    private Long totalToday;

    @Schema(description = "昨日报事报修总数")
    private Long totalYesterday;

    @Schema(description = "环比")
    private BigDecimal ringRateToday;

    public static HomeRepairDayCountRespVO of(){
        return HomeRepairDayCountRespVO.builder()
                .totalToday(0L)
                .totalYesterday(0L)
                .ringRateToday(BigDecimal.ZERO).build();
    }

}
