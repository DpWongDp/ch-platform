package com.sn.platform.module.maintenance.service.templatereport.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 保养工单统计查询DTO类
 * @date 2024/10/31
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "保养工单统计查询DTO类")
public class TemplateOrderStatisticsQueryDTO {

    @Schema(description = "统计开始时间")
    private LocalDateTime startTime;

    @Schema(description = "统计结束时间")
    private LocalDateTime endTime;

    @Schema(description = "统计状态标准(一般是已处理状态，据此划分已处理工单和未处理工单)")
    private String status;

    @Schema(description = "租户id集合")
    private List<Long> tenantIdList;

}
