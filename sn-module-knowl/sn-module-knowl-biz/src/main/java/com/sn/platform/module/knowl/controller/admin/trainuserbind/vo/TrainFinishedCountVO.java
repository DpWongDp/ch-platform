package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LLD
 * @date 2023/12/8
 */
@Schema(description = "管理后台 - 培训课程完成情况统计VO")
@Data
public class TrainFinishedCountVO {

    @Schema(description = "总数")
    private Long total;

    @Schema(description = "已完成课程数")
    private Long finishedNumber;

    @Schema(description = "未完成课程数")
    private Long unfinishedNumber;

    @Schema(description = "已完成课程数百分比")
    private BigDecimal finishedPercent;

    @Schema(description = "未完成课程数百分比")
    private BigDecimal unfinishedPercent;
}
