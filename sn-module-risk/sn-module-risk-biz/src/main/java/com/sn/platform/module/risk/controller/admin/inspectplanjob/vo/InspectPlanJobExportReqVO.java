package com.sn.platform.module.risk.controller.admin.inspectplanjob.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 检查计划定时任务 Excel 导出 Request VO，参数和 InspectPlanJobPageReqVO 是一致的")
@Data
public class InspectPlanJobExportReqVO {

    @Schema(description = "计划ID", example = "22001")
    private Long planId;

    @Schema(description = "计划对象(json)")
    private String conf;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "是否已经生成计划")
    private Integer state;

}
