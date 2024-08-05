package com.sn.platform.module.knowl.controller.admin.trainuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LLD
 * @date 2023/12/7
 */
@Schema(description = "管理后台 - 培训课程数统计VO")
@Data
public class TrainCourseCountVO {

    @Schema(description = "累计培训课程数")
    private Long courseTotal;

    @Schema(description = "本月培训课程数")
    private Long monthTotal;

    @Schema(description = "月环比")
    private BigDecimal monthQoq;

    @Schema(description = "年同比")
    private BigDecimal yearYoy;

}
