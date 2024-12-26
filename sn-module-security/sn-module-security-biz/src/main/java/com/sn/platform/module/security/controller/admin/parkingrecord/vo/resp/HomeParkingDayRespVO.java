package com.sn.platform.module.security.controller.admin.parkingrecord.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-车辆入场信息统计
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeParkingDayRespVO {

    @Schema(description = "今日进场数")
    private Long enterToday;

    @Schema(description = "昨日进场数")
    private Long enterYesterday;

    @Schema(description = "环比")
    private BigDecimal ringRateToday;

    public static HomeParkingDayRespVO of(){
        return HomeParkingDayRespVO.builder()
                .enterToday(0L)
                .enterYesterday(0L)
                .ringRateToday(BigDecimal.ZERO).build();
    }
}
