package com.sn.platform.module.energy.controller.admin.carbontarget.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 碳目标管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonTargetRespVO extends CarbonTargetBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "9016")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
