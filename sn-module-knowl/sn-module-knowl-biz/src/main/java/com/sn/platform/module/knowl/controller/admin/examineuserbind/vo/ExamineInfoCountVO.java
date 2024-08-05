package com.sn.platform.module.knowl.controller.admin.examineuserbind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LLD
 * @date 2023/12/8
 */
@Schema(description = "管理后台 - 考核考试数统计VO")
@Data
public class ExamineInfoCountVO {

    @Schema(description = "累计考试总次数")
    private Long examineTotal;

    @Schema(description = "本年考试次数")
    private Long yearTotal;

    @Schema(description = "年同比")
    private BigDecimal yearYoy;


}
