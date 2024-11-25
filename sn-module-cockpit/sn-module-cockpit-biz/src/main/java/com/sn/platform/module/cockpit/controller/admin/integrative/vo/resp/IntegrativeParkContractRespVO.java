package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 园区侧-签约指标 Response VO
 * @date 2024/11/25
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(园区侧)-签约指标响应类")
public class IntegrativeParkContractRespVO {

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

    public static IntegrativeParkContractRespVO of(){
        return IntegrativeParkContractRespVO.builder()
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
