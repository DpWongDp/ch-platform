package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SecurityAlarmCountQueryDTO {

    @Schema(description = "userId")
    private Long userId;

    @Schema(description = "week/month/year")
    @NotNull(message = "时间类型不能为空")
    private String dateType;

    @Schema(description = "参考order_type")
    private String orderType;
}
