package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 设备告警管理 Response VO")
@Data
@ToString(callSuper = true)
public class EventAlarmFaultTypeRespVO {
    @Schema(description = "总数")
    private Long total;
    @Schema(description = "类型")
    private Integer alarmType;
    @Schema(description = "类型")
    private Integer alarmChildType;
    @Schema(description = "类型名字")
    private  String alarmTypeName;

}
