package com.sn.platform.module.maintenance.controller.admin.orderreport.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 园区侧工单数量统计 Response VO
 * @date 2024/11/9
 */
@Data
@Builder
@Schema(description = "园区侧工单数量统计响应对象")
public class ParkOrderStatisticsRespVO {

    @Schema(description = "类型(1:保养;2:巡检;3:报修)")
    private Integer type;

    @Schema(description = "已处理总数")
    private Integer processedTotal;

    @Schema(description = "未处理总数")
    private Integer pendingTotal;

    @Schema(description = "总工单数")
    private Integer sumTotal;

    public static ParkOrderStatisticsRespVO of(Integer type){
        return ParkOrderStatisticsRespVO.builder()
                .type(type)
                .processedTotal(0)
                .pendingTotal(0)
                .sumTotal(0).build();
    }

}
