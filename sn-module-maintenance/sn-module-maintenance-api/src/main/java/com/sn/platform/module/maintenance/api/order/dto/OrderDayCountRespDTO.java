package com.sn.platform.module.maintenance.api.order.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.stream.IntStream;

/**
 * 按维度统计工单数量
 */
@Data
@Builder
public class OrderDayCountRespDTO {
    
    @Schema(description = "维度")
    private String dimension;
    
    @Schema(description = "工单数量")
    private Integer count;
    
    public static OrderDayCountRespDTO of(String dimension, Integer count) {
        return OrderDayCountRespDTO.builder()
                .dimension(dimension)
                .count(count)
                .build();
    }

    public static List<OrderDayCountRespDTO> getTodayList(){
        return IntStream.range(0, 23)
                .mapToObj(i -> OrderDayCountRespDTO.of(String.valueOf(i), 0))
                .toList();
    }
}