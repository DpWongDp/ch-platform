package com.sn.platform.module.energy.controller.admin.carbonpricedata.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳定价数据 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonPriceDataRespVO extends CarbonPriceDataBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "20261")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
