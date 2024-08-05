package com.sn.platform.module.energy.controller.admin.metering.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 电表,水表,气表用能 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeteringRespVO extends MeteringBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "11298")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
