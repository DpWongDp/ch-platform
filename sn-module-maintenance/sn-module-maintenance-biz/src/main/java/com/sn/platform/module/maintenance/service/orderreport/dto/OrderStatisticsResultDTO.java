package com.sn.platform.module.maintenance.service.orderreport.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单统计结果 DTO类
 * @date 2024/10/31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "工单统计结果 DTO类")
public class OrderStatisticsResultDTO {

    @Schema(description = "租户编号")
    private Long tenantId;

    @Schema(description = "租户名")
    private String tenantName;

    @Schema(description = "已处理数")
    private Integer processed;

    @Schema(description = "未处理数")
    private Integer pending;

    @Schema(description = "总数")
    private Integer summation;

}
