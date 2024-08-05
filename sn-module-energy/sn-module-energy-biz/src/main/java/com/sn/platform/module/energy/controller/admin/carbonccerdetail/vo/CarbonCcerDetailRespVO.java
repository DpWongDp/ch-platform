package com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳中和CCER明细 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonCcerDetailRespVO extends CarbonCcerDetailBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14264")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
