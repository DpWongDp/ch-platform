package com.sn.platform.module.event.api.event.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "事件管理 - 事件中心-BIM今日工单类型")
@Data
@ToString(callSuper = true)
public class OrderTypeByTodayRespDTO {
    @Schema(description  = "工单类型", name = "xAxisName")
    private String name;
    @Schema(description  = "数量", name = "xAxisName")
    private Long value;
}
