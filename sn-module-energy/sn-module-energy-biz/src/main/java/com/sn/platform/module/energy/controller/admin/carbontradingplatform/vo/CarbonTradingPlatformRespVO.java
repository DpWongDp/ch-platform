package com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳交易平台 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonTradingPlatformRespVO extends CarbonTradingPlatformBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "30617")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
