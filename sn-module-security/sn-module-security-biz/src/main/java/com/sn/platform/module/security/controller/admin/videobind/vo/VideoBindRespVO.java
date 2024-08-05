package com.sn.platform.module.security.controller.admin.videobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "安全管理 - 安全管理摄像绑定 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class VideoBindRespVO extends VideoBindBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "24803")
    private String id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
