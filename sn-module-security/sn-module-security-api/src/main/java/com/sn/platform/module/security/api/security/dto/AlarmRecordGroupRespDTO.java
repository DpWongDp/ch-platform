package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 告警记录分组统计 Response DTO
 * @date 2025/4/17
 */
@Data
@Builder
@Schema(description = "告警记录分组统计 Response DTO")
public class AlarmRecordGroupRespDTO {

    @Schema(description = "分项名称")
    private String name;

    @Schema(description = "告警数")
    private Long value;

}
