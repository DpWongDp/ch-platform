package com.sn.platform.module.event.controller.admin.centerorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

/**
 * @author LG
 * @description
 * @date 2024/01/25 10:16
 */
@Schema(description = "事件管理 - 事件中心-BIM今日工单统计")
@Data
@ToString(callSuper = true)
public class OrderStatusByTodayRespVO {
    @Schema(description  = "工单状态", name = "xAxisName")
    private String key;
    @Schema(description  = "数量", name = "xAxisName")
    private Long value;
}
