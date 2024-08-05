package com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Schema(description = "管理后台 - 黑白名单管理创建 Request VO")
@Data
public class BlacklistWhitelistByGroupCreateReqVO implements Serializable {
    
    @Schema(description = "组名")
    String groupName;
    
    @Schema(description = "AlarmEvent 的 ID，',' 隔开")
    String eventAlarmIds;
}
