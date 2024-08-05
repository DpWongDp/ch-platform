package com.sn.platform.module.event.api.event.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "事件管理 - 事件中心-BIM今日工单类型")
@Data
@ToString(callSuper = true)
public class OrderListChartRespDTO {
//"column1": "告警工单",
//        "column2": "2023/12/15 09:00",
//        "column3": "张三丰",
//        "column4": "未处理"
    @Schema(description  = "位置1", name = "xAxisName")
    private String column1;
    @Schema(description  = "位置2", name = "xAxisName")
    private String column2;
    @Schema(description  = "位置3", name = "xAxisName")
    private String column3;
    @Schema(description  = "位置4", name = "xAxisName")
    private String column4;
}
