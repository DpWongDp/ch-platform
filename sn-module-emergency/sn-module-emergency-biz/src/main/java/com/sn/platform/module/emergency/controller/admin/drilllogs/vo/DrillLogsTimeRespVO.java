package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 应急演练记录管理 Response VO")
@Data
@ToString(callSuper = true)
public class DrillLogsTimeRespVO {
    @Schema(description = "首日")
    private LocalDateTime firstDay;
    @Schema(description = "最后一天")
    private LocalDateTime lastDay;

    @Schema(description = "上个月")
    private LocalDateTime lastDate;
}
