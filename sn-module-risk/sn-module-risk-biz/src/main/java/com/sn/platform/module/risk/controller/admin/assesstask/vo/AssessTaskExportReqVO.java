package com.sn.platform.module.risk.controller.admin.assesstask.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 风险评估任务 Excel 导出 Request VO，参数和 AssessTaskPageReqVO 是一致的")
@Data
public class AssessTaskExportReqVO {

    @Schema(description = "风险清单名称", example = "李四")
    private String name;

    @Schema(description = "应用年度")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime year;

    @Schema(description = "截至提交时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] commitTime;

    @Schema(description = "流程Id", example = "4967")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "排序字段")
    private Integer indexSort;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
