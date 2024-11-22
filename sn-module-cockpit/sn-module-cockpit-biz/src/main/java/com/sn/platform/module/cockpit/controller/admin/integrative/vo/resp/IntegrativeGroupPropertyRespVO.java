package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱(集团侧)-物业运营响应对象
 * @date 2024/11/22
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(集团侧)-物业运营响应对象")
public class IntegrativeGroupPropertyRespVO {

    @Schema(description = "本年出租合同份数")
    private Integer rentalContractTotal;

    @Schema(description = "租赁合同净增长")
    private BigDecimal countNetGrowth;

    @Schema(description = "总新签份数")
    private Integer newSignatureCount;

    @Schema(description = "总续签份数")
    private Integer renewSignatureCount;

    @Schema(description = "总退租份数")
    private Integer returnSignatureCount;

    @Schema(description = "本年已租面积")
    private BigDecimal rentalAreaTotal;

    @Schema(description = "租赁面积净增长")
    private BigDecimal areaNetGrowth;

    @Schema(description = "新签面积总数")
    private BigDecimal newAreaCount;

    @Schema(description = "续签面积总数")
    private BigDecimal renewAreaCount;

    @Schema(description = "退租面积总数")
    private BigDecimal returnAreaCount;

    @Schema(description = "各租户租赁详情信息")
    private List<LeaseDetailData> data;

    @Data
    @Builder
    public static class LeaseDetailData{

        @Schema(description = "租户名称")
        private String tenantName;

        @Schema(description = "新签份数")
        private Integer newSignature;

        @Schema(description = "续签份数")
        private Integer renewSignature;

        @Schema(description = "退租份数")
        private Integer returnSignature;

        @Schema(description = "新签面积数")
        private BigDecimal newArea;

        @Schema(description = "续签面积数")
        private BigDecimal renewArea;

        @Schema(description = "退租面积数")
        private BigDecimal returnArea;

    }

    public static LeaseDetailData getData(String tenantName){
        return LeaseDetailData.builder()
                .tenantName(tenantName)
                .newSignature(0)
                .renewSignature(0)
                .returnSignature(0)
                .newArea(BigDecimal.ZERO)
                .renewArea(BigDecimal.ZERO)
                .returnArea(BigDecimal.ZERO).build();
    }

    public static IntegrativeGroupPropertyRespVO of(List<LeaseDetailData> data){
        return IntegrativeGroupPropertyRespVO.builder()
                .rentalContractTotal(0)
                .countNetGrowth(BigDecimal.ZERO)
                .newSignatureCount(0)
                .renewSignatureCount(0)
                .returnSignatureCount(0)
                .rentalAreaTotal(BigDecimal.ZERO)
                .areaNetGrowth(BigDecimal.ZERO)
                .newAreaCount(BigDecimal.ZERO)
                .renewAreaCount(BigDecimal.ZERO)
                .returnAreaCount(BigDecimal.ZERO)
                .data(data).build();
    }

}
