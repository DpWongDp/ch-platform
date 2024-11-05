package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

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
    @NotEmpty(message = "开始时间不能为空")
    private LocalDateTime startTime;
    
    @Schema(description = "结束时间")
    @NotEmpty(message = "结束时间不能为空")
    private LocalDateTime endTime;
    /**
     * 类型(根据业务自行定义)
     */
    @Schema(description = "类型")
    private Integer type;
    
    @Schema(description = "时间间隔")
    private Integer interval;
}
