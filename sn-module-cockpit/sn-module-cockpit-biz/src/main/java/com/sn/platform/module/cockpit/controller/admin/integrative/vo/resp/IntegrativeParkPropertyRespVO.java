package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱(园区侧)-物业运营响应对象
 * @date 2024/11/25
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(园区侧)-物业运营响应对象")
public class IntegrativeParkPropertyRespVO {

    @Schema(description = "本年出租合同份数")
    private Integer rentalContractTotal;

    @Schema(description = "租赁合同净增长")
    private BigDecimal countNetGrowth;

    @Schema(description = "新签份数")
    private Integer newSignature;

    @Schema(description = "续签份数")
    private Integer renewSignature;

    @Schema(description = "退租份数")
    private Integer returnSignature;

    @Schema(description = "本年已租面积")
    private BigDecimal rentalAreaTotal;

    @Schema(description = "租赁面积净增长")
    private BigDecimal areaNetGrowth;

    @Schema(description = "新签面积数")
    private BigDecimal newArea;

    @Schema(description = "续签面积数")
    private BigDecimal renewArea;

    @Schema(description = "退租面积数")
    private BigDecimal returnArea;

    public static IntegrativeParkPropertyRespVO of(){
        return IntegrativeParkPropertyRespVO.builder()
                .rentalContractTotal(0)
                .countNetGrowth(BigDecimal.ZERO)
                .newSignature(0)
                .renewSignature(0)
                .returnSignature(0)
                .rentalAreaTotal(BigDecimal.ZERO)
                .areaNetGrowth(BigDecimal.ZERO)
                .newArea(BigDecimal.ZERO)
                .renewArea(BigDecimal.ZERO)
                .returnArea(BigDecimal.ZERO).build();
    }

}
