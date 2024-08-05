package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
public class SecurityAiAlarmRespDTO {

    @Schema(description = "结果")
    private SecurityAiAlarmDataRespDTO data;

}
