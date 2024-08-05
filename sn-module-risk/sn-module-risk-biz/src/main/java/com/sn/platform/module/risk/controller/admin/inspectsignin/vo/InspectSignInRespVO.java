package com.sn.platform.module.risk.controller.admin.inspectsignin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 检查人员签到 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectSignInRespVO extends InspectSignInBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26341")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
