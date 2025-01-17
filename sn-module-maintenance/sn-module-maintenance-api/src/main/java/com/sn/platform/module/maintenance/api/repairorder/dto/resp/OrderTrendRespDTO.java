package com.sn.platform.module.maintenance.api.repairorder.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 报修工单趋势 response DTO
 * @date 2025/1/16
 */
@Data
@Builder
public class OrderTrendRespDTO {

    @Schema(description = "标签")
    private String label;

    @Schema(description = "总数")
    private Integer total;

    @Schema(description = "已处理总数")
    private Integer processed;

    @Schema(description = "未处理总数")
    private Integer pending;

    public static OrderTrendRespDTO of(String label){
        return OrderTrendRespDTO.builder()
                .label(label)
                .total(0)
                .processed(0)
                .pending(0).build();
    }

}
