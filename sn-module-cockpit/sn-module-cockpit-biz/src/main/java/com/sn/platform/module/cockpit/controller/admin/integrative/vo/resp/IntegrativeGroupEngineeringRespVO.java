package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱(集团侧)-工程项目响应对象
 * @date 2024/11/22
 */
@Data
@Builder
@Schema(description = "综合驾驶舱(集团侧)-工程项目响应对象")
public class IntegrativeGroupEngineeringRespVO {

    @Schema(description = "工程项目总数")
    private Integer projectTotal;

    @Schema(description = "计划投资总额")
    private BigDecimal investmentTotal;

    @Schema(description = "完成情况")
    private ProjectData finish;

    @Schema(description = "逾期情况")
    private ProjectData overdue;

    @Schema(description = "投资情况")
    private InvestmentData investment;

    @Data
    @Builder
    public static class ProjectData{

        @Schema(description = "已完成数/已逾期数")
        private Integer completed;

        @Schema(description = "未完成数/未逾期数")
        private Integer uncompleted;

        @Schema(description = "总数")
        private Integer total;

    }

    @Data
    @Builder
    public static class InvestmentData{

        @Schema(description = "已完成金额")
        private BigDecimal completed;

        @Schema(description = "未完成金额")
        private BigDecimal uncompleted;

        @Schema(description = "总金额")
        private BigDecimal total;

    }

    public static IntegrativeGroupEngineeringRespVO of(){
        return IntegrativeGroupEngineeringRespVO.builder()
                .projectTotal(0)
                .investmentTotal(BigDecimal.ZERO)
                .finish(
                        ProjectData.builder()
                                .completed(0)
                                .uncompleted(0)
                                .total(0).build()
                )
                .overdue(
                        ProjectData.builder()
                                .completed(0)
                                .uncompleted(0)
                                .total(0).build()
                )
                .investment(
                        InvestmentData.builder()
                                .completed(BigDecimal.ZERO)
                                .uncompleted(BigDecimal.ZERO)
                                .total(BigDecimal.ZERO).build()
                ).build();
    }
}
