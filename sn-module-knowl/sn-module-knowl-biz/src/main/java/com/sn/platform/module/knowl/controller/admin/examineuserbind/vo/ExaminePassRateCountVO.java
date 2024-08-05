package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LLD
 * @date 2023/12/8
 */
@Schema(description = "管理后台 - 考核合格率统计VO")
@Data
public class ExaminePassRateCountVO {

    @Schema(description = "总数")
    private Long total;

    @Schema(description = "考核及格数")
    private Long passNumber;

    @Schema(description = "考核不及格数")
    private Long failureNumber;

    @Schema(description = "考核及格数百分比")
    private BigDecimal passPercent;

    @Schema(description = "考核不及格数百分比")
    private BigDecimal failurePercent;
}
