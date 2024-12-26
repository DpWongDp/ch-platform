package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 首页(驾驶舱)-告警工单统计
 * @date 2024/12/26
 */
@Data
@Builder
public class HomeOrderStatisticRespVO {

    @Schema(description = "今日工单总数")
    private BigDecimal total;

    @Schema(description = "今日待处理工单总数")
    private BigDecimal unconfirmedTotal;

    public static HomeOrderStatisticRespVO of(){
        return HomeOrderStatisticRespVO.builder()
                .total(BigDecimal.ZERO)
                .unconfirmedTotal(BigDecimal.ZERO).build();
    }

}
