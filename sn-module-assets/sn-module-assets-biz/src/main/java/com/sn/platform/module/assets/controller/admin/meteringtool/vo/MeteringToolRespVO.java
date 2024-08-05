package com.sn.platform.module.assets.controller.admin.meteringtool.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 计量工具 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeteringToolRespVO extends MeteringToolBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21552")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
