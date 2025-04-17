package com.sn.platform.module.security.api.security.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sn.platform.framework.common.util.date.DateUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 告警趋势Request DTO
 * @date 2025/4/17
 */
@Data
@Builder
@Schema(description = "告警趋势Request DTO")
public class AlarmTrendReqDTO {

    @Schema(description = "开始时间")
    @NotNull(message = "开始时间不能为空")
    @JsonFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @NotNull(message = "结束时间不能为空")
    @JsonFormat(pattern = DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "时间维度(0:时;1:天;2:周;3:月;4:季度;5:年;)")
    @NotNull(message = "时间维度不能为空")
    private Integer interval;
}
