package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧)-运营分析(本月/本年截止当月)响应对象
 * @date 2024/11/26
 */
@Data
@Builder
public class OperationalGroupRentRespVO {

    @Schema(description = "总应收租金")
    private BigDecimal receivableTotal;

    @Schema(description = "总实收租金")
    private BigDecimal receivedTotal;

    @Schema(description = "总未收租金")
    private BigDecimal uncollectedTotal;

    @Schema(description = "总租金回收率")
    private BigDecimal recoveryRateTotal;

    @Schema(description = "各租户租金收缴情况")
    private List<TenantRentData> data;

    @Data
    @Builder
    public static class TenantRentData{

        @Schema(description = "租户名称")
        private String tenantName;

        @Schema(description = "应收租金")
        private BigDecimal receivable;

        @Schema(description = "实收租金")
        private BigDecimal received;

        @Schema(description = "未收租金")
        private BigDecimal uncollected;

        @Schema(description = "租金回收率")
        private BigDecimal recoveryRate;

    }

    public static TenantRentData getData(String tenantName){
        return TenantRentData.builder()
                .tenantName(tenantName)
                .receivable(BigDecimal.ZERO)
                .received(BigDecimal.ZERO)
                .uncollected(BigDecimal.ZERO)
                .recoveryRate(BigDecimal.ZERO).build();
    }

    public static OperationalGroupRentRespVO of(List<TenantRentData> data){
        return OperationalGroupRentRespVO.builder()
                .receivableTotal(BigDecimal.ZERO)
                .receivedTotal(BigDecimal.ZERO)
                .uncollectedTotal(BigDecimal.ZERO)
                .recoveryRateTotal(BigDecimal.ZERO)
                .data(data).build();
    }

}
