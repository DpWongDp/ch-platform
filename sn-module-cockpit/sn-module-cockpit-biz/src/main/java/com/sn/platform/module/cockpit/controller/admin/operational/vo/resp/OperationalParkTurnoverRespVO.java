package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(园区侧)-房源流转响应类
 * @date 2024/11/27
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(园区侧)-房源流转响应类")
public class OperationalParkTurnoverRespVO {

    @Schema(description = "当前年")
    private String lastYear;

    @Schema(description = "上一年")
    private String thisYear;

    @Schema(description = "上年流转率")
    private BigDecimal lastRate;

    @Schema(description = "本年流转率")
    private BigDecimal currentRate;

    @Schema(description = "本年平均计租率")
    private BigDecimal averageRentedAreaRate;

    @Schema(description = "本年出租率")
    private BigDecimal rentedAreaRate;

    @Schema(description = "空置面积")
    private BigDecimal emptyArea;

    @Schema(description = "本年计租均价")
    private BigDecimal averagePrice;

    public static OperationalParkTurnoverRespVO of(String lastYear,String thisYear){
        return OperationalParkTurnoverRespVO.builder()
                .lastYear(lastYear)
                .thisYear(thisYear)
                .lastRate(BigDecimal.ZERO)
                .currentRate(BigDecimal.ZERO)
                .averageRentedAreaRate(BigDecimal.ZERO)
                .rentedAreaRate(BigDecimal.ZERO)
                .emptyArea(BigDecimal.ZERO)
                .averagePrice(BigDecimal.ZERO).build();
    }

}
