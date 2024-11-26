package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧)-招商总览-租赁合同及销售合同响应类
 * @date 2024/11/26
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(集团侧)-招商总览-租赁合同及销售合同响应类")
public class OperationalGroupLeaseOrSaleRespVO {

    @Schema(description = "总完成数")
    private BigDecimal completedTotal;

    @Schema(description = "总未完成数")
    private BigDecimal uncompletedTotal;

    @Schema(description = "指标总数")
    private BigDecimal indicatorTotal;

    @Schema(description = "总完成率")
    private BigDecimal totalRate;

    @Schema(description = "各租户指标详情")
    private List<LeaseOrSaleData> data;

    @Data
    @Builder
    public static class LeaseOrSaleData {

        @Schema(description = "租户名称")
        private String tenantName;

        @Schema(description = "完成数")
        private BigDecimal completed;

        @Schema(description = "未完成数")
        private BigDecimal uncompleted;

        @Schema(description = "指标数")
        private BigDecimal indicator;

        @Schema(description = "完成率")
        private BigDecimal rate;
    }

    public static LeaseOrSaleData getData(String tenantName){
        return LeaseOrSaleData.builder()
                .tenantName(tenantName)
                .completed(BigDecimal.ZERO)
                .uncompleted(BigDecimal.ZERO)
                .indicator(BigDecimal.ZERO)
                .rate(BigDecimal.ZERO).build();
    }

    public static OperationalGroupLeaseOrSaleRespVO of(List<LeaseOrSaleData> data){
        return OperationalGroupLeaseOrSaleRespVO.builder()
                .completedTotal(BigDecimal.ZERO)
                .uncompletedTotal(BigDecimal.ZERO)
                .indicatorTotal(BigDecimal.ZERO)
                .totalRate(BigDecimal.ZERO)
                .data(data).build();
    }

}
