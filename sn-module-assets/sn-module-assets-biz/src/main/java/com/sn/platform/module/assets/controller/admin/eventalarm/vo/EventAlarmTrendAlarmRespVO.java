package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 设备告警图表管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmTrendAlarmRespVO {
    @Schema(description = "时间列表")
    private List<String> date;
    @Schema(description = "数据列表")
    private List list;
}
