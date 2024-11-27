package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(园区)-租金考核响应类
 * @date 2024/11/27
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(园区)-租金考核响应类")
public class OperationalParkCollectionRespVO {

    @Schema(description = "截止当月应收(万元)")
    private BigDecimal receivableTotal;

    @Schema(description = "截止当月实收(万元)")
    private BigDecimal receivedTotal;

    @Schema(description = "截止当月未收(万元)")
    private BigDecimal uncollectedTotal;

    @Schema(description = "租金回收率")
    private BigDecimal recoveryRateTotal;

    @Schema(description = "租金收缴详情")
    private List<RentData> data;

    @Data
    @Builder
    public static class RentData{

        @Schema(description = "月份")
        private String month;

        @Schema(description = "应收租金")
        private BigDecimal receivable;

        @Schema(description = "实收租金")
        private BigDecimal received;

        @Schema(description = "租金回收率")
        private BigDecimal recoveryRate;

    }

    public static RentData getData(String month){
        return RentData.builder()
                .month(month)
                .receivable(BigDecimal.ZERO)
                .received(BigDecimal.ZERO)
                .recoveryRate(BigDecimal.ZERO).build();
    }

    public static OperationalParkCollectionRespVO of(List<RentData> data){
        return OperationalParkCollectionRespVO.builder()
                .receivableTotal(BigDecimal.ZERO)
                .receivedTotal(BigDecimal.ZERO)
                .uncollectedTotal(BigDecimal.ZERO)
                .recoveryRateTotal(BigDecimal.ZERO)
                .data(data).build();
    }
}
