package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 能效分析 Request VO")
@ToString(callSuper = true)
@Data
public class MeteringProductStatisticsReqVO {
    @Schema(description = "物量类型")
    private int volumeType;
    @Schema(description = "统计周期")
    private String spaceId;
    @Schema(description = "开始时间")
    private String startTime;
    @Schema(description = "结束时间")
    private String endTime;
    @Schema(description = "时间统计类型")
    private String timeType;
    @Schema(description = " 工程名称")
    private String projectName;
    @Schema(description = "工艺名称")
    private String processName;

}
