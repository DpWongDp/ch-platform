package com.sn.platform.module.emergency.controller.admin.drillplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
@Data
public class DrillPlanJobReqVo {
    @Schema(description = "应急演练计划cron表达式", example = "王五")
    private String cron;

    @Schema(description = "应急预案名字", example = "1")
    private String jobName;

    @Schema(description = "发布人", example = "1")
    private String author;

    @Schema(description = "对应的job", example = "22756")
    private String executorHandler;

    @Schema(description = "应急演练计划id", example = "6802")
    private Long id;
    @Schema(description = "详情")
    private String rank;
    @Schema(description = "1,开启、0,关闭")
    private int status;
}
