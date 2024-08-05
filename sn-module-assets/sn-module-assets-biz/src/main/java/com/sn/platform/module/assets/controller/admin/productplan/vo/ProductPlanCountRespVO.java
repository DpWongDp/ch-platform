package com.sn.platform.module.assets.controller.admin.productplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 生产计划派工统计 Response VO")
@Data
@ToString(callSuper = true)
public class ProductPlanCountRespVO {

    @Schema(description = "完成率")
    private BigDecimal finishRate;

    @Schema(description = "总数")
    private BigDecimal total;

    @Schema(description = "完成")
    private BigDecimal finish;

    @Schema(description = "未完成")
    private BigDecimal notFinish;

    @Schema(description = "时间")
    private String time;

}
