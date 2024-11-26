package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧)-招商总览-签约指标响应类
 * @date 2024/11/26
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(集团侧)-招商总览-签约指标响应类")
public class OperationalGroupSigningRespVO {

    @Schema(description = "总完成数")
    private Integer completedTotal;

    @Schema(description = "总未完成数")
    private Integer uncompletedTotal;

    @Schema(description = "指标总数")
    private Integer indicatorTotal;

    @Schema(description = "总完成率")
    private BigDecimal totalRate;

    @Schema(description = "各租户指标详情")
    private List<SigningData> data;

    @Data
    @Builder
    public static class SigningData{

        @Schema(description = "租户名称")
        private String tenantName;

        @Schema(description = "完成数")
        private Integer completed;

        @Schema(description = "未完成数")
        private Integer uncompleted;

        @Schema(description = "指标数")
        private Integer indicator;

        @Schema(description = "完成率")
        private BigDecimal rate;
    }

    public static SigningData getData(String tenantName){
        return SigningData.builder()
                .tenantName(tenantName)
                .completed(0)
                .uncompleted(0)
                .indicator(0)
                .rate(BigDecimal.ZERO).build();
    }

    public static OperationalGroupSigningRespVO of(List<SigningData> data){
        return OperationalGroupSigningRespVO.builder()
                .completedTotal(0)
                .uncompletedTotal(0)
                .indicatorTotal(0)
                .totalRate(BigDecimal.ZERO)
                .data(data).build();
    }

}
