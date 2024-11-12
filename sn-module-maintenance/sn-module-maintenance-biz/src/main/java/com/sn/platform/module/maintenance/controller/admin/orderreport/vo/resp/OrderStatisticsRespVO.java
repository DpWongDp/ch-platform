package com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp;

import com.sn.platform.module.maintenance.service.orderreport.dto.OrderStatisticsResultDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 工单统计 Response VO类
 * @date 2024/10/31
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工单统计 Response VO类")
public class OrderStatisticsRespVO {

    @Schema(description = "统计细则")
    private List<OrderStatisticsResultDTO> statistics;

    @Schema(description = "已处理总数")
    private Integer processedTotal;

    @Schema(description = "未处理总数")
    private Integer pendingTotal;

    @Schema(description = "总工单数")
    private Integer sumTotal;

}
