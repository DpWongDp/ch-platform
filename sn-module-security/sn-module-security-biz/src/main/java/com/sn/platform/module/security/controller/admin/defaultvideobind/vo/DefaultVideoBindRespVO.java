package com.sn.platform.module.security.controller.admin.defaultvideobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "安全管理 - 安全管理默认摄像选择 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DefaultVideoBindRespVO extends DefaultVideoBindBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "9888")
    private String id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
