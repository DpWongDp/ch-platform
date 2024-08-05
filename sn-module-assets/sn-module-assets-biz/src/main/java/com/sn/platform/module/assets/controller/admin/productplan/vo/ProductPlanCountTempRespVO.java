package com.sn.platform.module.assets.controller.admin.productplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 生产计划派工统计 Response VO")
@Data
@ToString(callSuper = true)
public class ProductPlanCountTempRespVO {

    @Schema(description = "完成率")
    private BigDecimal finishRate;

    @Schema(description = "时间")
    private String time;

}
