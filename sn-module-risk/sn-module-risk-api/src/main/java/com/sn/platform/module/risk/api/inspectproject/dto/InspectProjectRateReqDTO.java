package com.sn.platform.module.risk.api.inspectproject.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>安全检查项目比率请求 DTO</h1>
 * @author laona
 * @since 2023/12/4
 */
@Schema(description = "RPC 服务 - 安全检查项目比率 Request DTO")
@Data
public class InspectProjectRateReqDTO implements Serializable {
    private static final long serialVersionUID = -2993190988432232451L;
    
    @Schema(description = "创建时间")
    @NotEmpty(message = "创建时间不能为空")
    private LocalDateTime[] createTime;
}
