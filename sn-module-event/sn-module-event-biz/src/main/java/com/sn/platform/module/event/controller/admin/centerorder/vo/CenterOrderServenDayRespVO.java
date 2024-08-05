package com.sn.platform.module.event.controller.admin.centerorder.vo;

import cn.hutool.json.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "事件管理 - 事件中心-Bim近7天工单趋势(折线图-矩阵)")
@Data
@ToString(callSuper = true)
public class CenterOrderServenDayRespVO {
    @Schema(description  = "x轴数据", name = "xAxisName")
    private List<String> xData;
    @Schema(description  = "y轴数据", name = "xAxisName")
    private JSONObject data;
}
