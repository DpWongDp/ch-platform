package com.sn.platform.module.risk.api.inspectrecord.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <h1>安全检查记录请求 DTO</h1>
 * @author laona
 * @since 2023/12/4
 */
@Schema(description = "RPC 服务 - 安全检查记录 Request DTO")
@Data
public class InspectRecordTaskReqDTO implements Serializable {
    private static final long serialVersionUID = 1724004523338448850L;
    
    @Schema(description = "创建时间")
    private LocalDateTime[] createTime;
}
