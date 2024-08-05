package com.sn.platform.module.risk.api.casualphoto.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>安全随手拍请求DTO</h1>
 * @author laona
 * @since 2023/12/5
 */
@Schema(description = "RPC 服务 - 安全随手拍 Request DTO")
@Data
public class CasualPhotoCntReqDTO implements Serializable {
    private static final long serialVersionUID = 7659213110660157159L;
    
    @Schema(description = "创建时间")
    @NotEmpty(message = "创建时间不能为空")
    private LocalDateTime[] createTime;
}
