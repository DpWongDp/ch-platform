package com.sn.platform.module.event.controller.admin.centerorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "事件管理 - 事件中心-事件趋势查询")
@Data
@ToString(callSuper = true)
public class CenterOrderTypeCountReqVO {

    @Schema(description = "统计类型详见枚举event_count_type")
    private Integer countType;

    @Schema(description = "统计时间区间开始时间", example = "2023-01-01 00:00:00")
    private String startTime;

    @Schema(description = "统计时间区间结束时间", example = "2023-01-01 00:00:00")
    private String endTime;

    @Schema(description = "参考even_type字典事件类型")
    private Integer eventType;


}
