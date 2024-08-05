package com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 黑白名单管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BlacklistWhitelistRespVO extends BlacklistWhitelistBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3001")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
