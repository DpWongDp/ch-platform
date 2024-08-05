package com.sn.platform.module.event.api.event.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "事件管理 - 事件中心-BIM今日工单统计")
@Data
@ToString(callSuper = true)
public class OrderStatusByTodayRespDTO {
    @Schema(description  = "工单状态", name = "xAxisName")
    private String key;
    @Schema(description  = "数量", name = "xAxisName")
    private Long value;
}
