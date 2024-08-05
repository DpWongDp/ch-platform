package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 工单记录管理 Excel 导出 Request VO，参数和 TemplateOrderPageReqVO 是一致的")
@Data
public class TemplateOrderExportReqVO {

    @Schema(description = "计划id", example = "28976")
    private Long planId;

    @Schema(description = "工单编号")
    private String orderCode;

    @Schema(description = "名称", example = "李四")
    private String name;

    @Schema(description = "保养开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeStartTime;

    @Schema(description = "有限时间期限")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] periodEndTime;

    @Schema(description = "巡检完整结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeEndTime;

    @Schema(description = "当前处理人id", example = "5795")
    private Long userId;

    @Schema(description = "状态 系统参数maintenanceOrderStatus", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
