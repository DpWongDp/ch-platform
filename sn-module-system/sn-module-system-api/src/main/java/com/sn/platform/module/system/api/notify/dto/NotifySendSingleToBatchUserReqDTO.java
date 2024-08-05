package com.sn.platform.module.system.api.notify.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Schema(description = "RPC 服务 - 站内信发送给 Admin 用户 Request DTO")
@Data
public class NotifySendSingleToBatchUserReqDTO {

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "用户编号不能为空")
    private List<Long> userIds;

    @Schema(description = "站内信模板编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "站内信模板编号不能为空")
    private String templateCode;
    
    @Schema(description = "邮件模板参数")
    private Map<String, Object> templateParams;
}