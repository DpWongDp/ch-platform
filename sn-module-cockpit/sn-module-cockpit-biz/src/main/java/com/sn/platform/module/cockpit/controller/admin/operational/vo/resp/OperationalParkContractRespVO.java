package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(园区侧)-招商总览响应类
 * @date 2024/11/26
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(园区侧)-招商总览响应类")
public class OperationalParkContractRespVO {

    @Schema(description = "签约指标总数")
    private Integer signingTotal;

    @Schema(description = "签约指标已完成数")
    private Integer signingCompleted;

    @Schema(description = "签约指标未完成数")
    private Integer signingUncompleted;

    @Schema(description = "租赁合同签约额总数")
    private BigDecimal leaseTotal;

    @Schema(description = "租赁合同签约额已完成数")
    private BigDecimal leaseCompleted;

    @Schema(description = "租赁合同签约额未完成数")
    private BigDecimal leaseUncompleted;

    @Schema(description = "销售合同签约额总数")
    private BigDecimal saleTotal;

    @Schema(description = "销售合同签约额已完成数")
    private BigDecimal saleCompleted;

    @Schema(description = "销售合同签约额未完成数")
    private BigDecimal saleUncompleted;

    public static OperationalParkContractRespVO of(){
        return OperationalParkContractRespVO.builder()
                .signingTotal(0)
                .signingCompleted(0)
                .signingUncompleted(0)
                .leaseTotal(BigDecimal.ZERO)
                .leaseCompleted(BigDecimal.ZERO)
                .leaseUncompleted(BigDecimal.ZERO)
                .saleTotal(BigDecimal.ZERO)
                .saleCompleted(BigDecimal.ZERO)
                .saleUncompleted(BigDecimal.ZERO).build();
    }
}
