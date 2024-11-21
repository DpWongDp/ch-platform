package com.sn.platform.module.security.controller.admin.visitrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Data
@Schema(description = "统计访客预约和到访请求对象类")
public class VisitorVisitReportReqVO {

    @Schema(description = "开始时间")
    @NotNull(message = "开始时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @NotNull(message = "结束时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "租户ID")
    @NotNull(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "时间类型(0:时，1：天，2：周，3：月，4：季度，5：年)")
    @NotNull(message = "时间类型不能为空")
    private Integer interval;

    /**
     * 类型(根据业务自行定义)
     */
    @Schema(description = "类型")
    private Integer type;
}
