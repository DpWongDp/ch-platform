package com.sn.platform.module.maintenance.api.repairorder.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 统计各类工单状态数 request DTO
 * @date 2025/1/8
 */
@Data
@Builder
public class CountOrderStatusRespDTO {

    @Schema(description = "类型(1:保养;2:巡检;3:报修)")
    private Integer type;

    @Schema(description = "已处理总数")
    private Integer processedTotal;

    @Schema(description = "未处理总数")
    private Integer pendingTotal;

    @Schema(description = "总工单数")
    private Integer sumTotal;

    public static CountOrderStatusRespDTO of(Integer orderType){
        return CountOrderStatusRespDTO.builder()
                .type(orderType)
                .processedTotal(0)
                .pendingTotal(0)
                .sumTotal(0).build();
    }

}
