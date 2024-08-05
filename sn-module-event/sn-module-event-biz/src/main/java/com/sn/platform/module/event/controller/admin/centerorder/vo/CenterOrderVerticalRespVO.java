package com.sn.platform.module.event.controller.admin.centerorder.vo;

import cn.hutool.json.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "事件管理 - 事件中心-BIM今日工单类型")
@Data
@ToString(callSuper = true)
public class CenterOrderVerticalRespVO {
    @Schema(description  = "x轴数据", name = "xAxisName")
    private List<String> xData;
    @Schema(description  = "y轴数据", name = "xAxisName")
    private JSONObject chartdata;
}
