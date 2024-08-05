package com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 黑白名单管理更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BlacklistWhitelistUpdateReqVO extends BlacklistWhitelistBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3001")
    @NotNull(message = "主键ID不能为空")
    private Long id;

}
