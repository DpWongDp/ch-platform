package com.sn.platform.module.energy.api.metering.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * <h1>能源集团统计 reqVO</h1>
 *
 * @author laona
 * 能源模块 全局入参
 * @since 2024-10-31
 */
@Schema(name = "能源集团统计 reqVO")
@Data
@NoArgsConstructor(staticName = "of")
public class EnergyGroupCountReqDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 9192187235813031424L;

    @Schema(description = "开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "时间间隔(0:时;1:天;2:周;3:月;4:季度;5:年)")
    private Integer interval;

    @Schema(description = "能源类型 - 1:电 2:水 3:气")
    @NotNull(message = "能源类型不能为空")
    private Integer energyType;

    @Schema(description = "租户ID")
    private Long tenantId;


}
