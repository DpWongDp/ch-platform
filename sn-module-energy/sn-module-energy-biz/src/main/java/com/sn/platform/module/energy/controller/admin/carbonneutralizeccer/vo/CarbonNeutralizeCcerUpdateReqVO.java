package com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳中和CCER更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonNeutralizeCcerUpdateReqVO extends CarbonNeutralizeCcerBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "702")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
