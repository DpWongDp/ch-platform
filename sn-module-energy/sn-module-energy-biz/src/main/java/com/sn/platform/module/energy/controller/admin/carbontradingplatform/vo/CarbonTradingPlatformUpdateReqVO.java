package com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳交易平台更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonTradingPlatformUpdateReqVO extends CarbonTradingPlatformBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30617")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
