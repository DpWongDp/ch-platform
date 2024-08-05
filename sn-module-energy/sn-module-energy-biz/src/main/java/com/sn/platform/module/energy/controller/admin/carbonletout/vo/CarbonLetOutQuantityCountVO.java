package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 统计-碳排放量 VO
 * @author LLD
 * @date 2024/5/22
 */
@Data
public class CarbonLetOutQuantityCountVO {

    @Schema(description = "碳排量")
    private BigDecimal carbonLetOut;

    @Schema(description = "碳目标")
    private BigDecimal carbonTarget;

    @Schema(description = "已消耗")
    private BigDecimal expend;
}
