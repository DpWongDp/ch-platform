package com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 黑白名单管理创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class BlacklistWhitelistCreateReqVO extends BlacklistWhitelistBaseVO {

}
