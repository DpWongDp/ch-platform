package com.sn.platform.module.risk.api.inspectrecord.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 安全检查问题率 Request DTO
 * @author laona
 * @since 2023/12/5
 */
@Schema(description = "RPC 服务 - 安全检查问题率 Request DTO")
@Data
public class InspectRecordQuestionRateReqDTO  implements Serializable {
    private static final long serialVersionUID = 1724004523338448850L;
    
    @Schema(description = "创建时间")
    private LocalDateTime[] createTime;
    
}
