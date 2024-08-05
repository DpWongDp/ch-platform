package com.sn.platform.module.energy.controller.admin.carbonquota.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳配额 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonQuotaRespVO extends CarbonQuotaBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5682")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
