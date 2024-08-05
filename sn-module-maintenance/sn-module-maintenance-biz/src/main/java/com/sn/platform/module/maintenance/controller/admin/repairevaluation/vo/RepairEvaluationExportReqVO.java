package com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 报修工单评价管理 Excel 导出 Request VO，参数和 RepairEvaluationPageReqVO 是一致的")
@Data
public class RepairEvaluationExportReqVO {

    @Schema(description = "响应效率评价分")
    private Double responseEfficiency;

    @Schema(description = "服务质量评价分")
    private Double serviceQuality;

    @Schema(description = "满意度评价分")
    private Double satisfaction;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "工单id", example = "27301")
    private Long orderId;
}
