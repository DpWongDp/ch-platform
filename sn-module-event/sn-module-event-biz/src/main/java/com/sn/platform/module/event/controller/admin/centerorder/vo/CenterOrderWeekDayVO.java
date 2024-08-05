package com.sn.platform.module.event.controller.admin.centerorder.vo;

import cn.hutool.core.date.DateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author ZhangHuaHui
 * @description
 * @date 2023/11/15 10:16
 */
@Schema(description = "事件管理 - 事件中心-事件趋势查询")
@Data
@ToString(callSuper = true)
public class CenterOrderWeekDayVO {

    @Schema(description = "一周的开始时间", name = "start")
    private DateTime weekStart;
    @Schema(description  = "一周的结束时间", name = "start")
    private DateTime weekEnd;

    @Schema(description  = "图表x轴名称", name = "xAxisName")
    private String xAxisName;

    public CenterOrderWeekDayVO() {

    }

    public CenterOrderWeekDayVO(List<DateTime> localDates) {
        this.weekStart = localDates.get(0);
        this.weekEnd = localDates.get(localDates.size() - 1);
    }
}