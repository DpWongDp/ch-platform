package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱(园区侧)-运营分析响应对象
 * @date 2024/11/26
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(园区侧)-运营分析响应对象")
public class IntegrativeParkOperationalRespVO {

    @Schema(description = "本月应收租金")
    private BigDecimal receivable;

    @Schema(description = "本月实收")
    private BigDecimal received;

    @Schema(description = "本月未收")
    private BigDecimal uncollected;

    @Schema(description = "本月租金回收率")
    private BigDecimal recoveryRate;

    @Schema(description = "截止当月应收租金")
    private BigDecimal receivableTotal;

    @Schema(description = "截止当月实收租金")
    private BigDecimal receivedTotal;

    @Schema(description = "截止当月未收租金")
    private BigDecimal uncollectedTotal;

    @Schema(description = "截止当月租金回收率")
    private BigDecimal recoveryTotalRate;

    public static IntegrativeParkOperationalRespVO of(){
        return IntegrativeParkOperationalRespVO.builder()
                .receivable(BigDecimal.ZERO)
                .received(BigDecimal.ZERO)
                .uncollected(BigDecimal.ZERO)
                .recoveryRate(BigDecimal.ZERO)
                .receivableTotal(BigDecimal.ZERO)
                .receivedTotal(BigDecimal.ZERO)
                .uncollectedTotal(BigDecimal.ZERO)
                .recoveryTotalRate(BigDecimal.ZERO).build();
    }

}
