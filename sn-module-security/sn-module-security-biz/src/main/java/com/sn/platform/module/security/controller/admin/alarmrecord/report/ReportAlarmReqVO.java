package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * <h1>报表告警工单reqVO</h1>
 *
 * @author laona
 * @since 2024-11-04
 */
@Data
@Schema(description = "管理后台 - 报表告警工单reqVO")
public class ReportAlarmReqVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 7736043593588771947L;
    
    @Schema(description = "开始时间")
    @NotNull(message = "开始时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;
    
    @Schema(description = "结束时间")
    @NotNull(message = "结束时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;
    /**
     * 类型(根据业务自行定义)
     */
    @Schema(description = "类型")
    private Integer type;
    
    @Schema(description = "时间间隔")
    private Integer interval;
}
