package com.sn.platform.module.security.controller.admin.parkingrecord.vo.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 获取过车记录趋势 Request VO
 * @date 2024/11/20
 */
@Data
@Schema(description = "获取过车记录趋势请求对象")
public class ParkingRecordStatisticsReqVO {

    @Schema(description = "开始时间")
    @NotNull(message = "开始时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @NotNull(message = "结束时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "时间间隔(0:时;1:天;2:周;3:月;4:季度;5:年)")
    @NotNull(message = "时间间隔不能为空")
    private Integer interval;

    @Schema(description = "停车场编号")
    private String parkingCodes;

}
