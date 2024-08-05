package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 能耗排行  Resp VO
 *
 * @author ZhangHH
 */
@Data
public class MeteringEnergyRankingRespVO {

    @Schema(description = "名称")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "数值")
    @ExcelProperty("数值")
    private BigDecimal value;
}
