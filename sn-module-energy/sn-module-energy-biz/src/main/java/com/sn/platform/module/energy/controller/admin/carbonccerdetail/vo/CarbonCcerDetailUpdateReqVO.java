package com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳中和CCER明细更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonCcerDetailUpdateReqVO extends CarbonCcerDetailBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "14264")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
