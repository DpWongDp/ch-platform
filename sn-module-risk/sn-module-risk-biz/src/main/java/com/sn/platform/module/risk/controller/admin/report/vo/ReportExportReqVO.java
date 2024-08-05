package com.sn.platform.module.risk.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 风险评估报告 Excel 导出 Request VO，参数和 ReportPageReqVO 是一致的")
@Data
public class ReportExportReqVO {

    @Schema(description = "评估报告名称", example = "赵六")
    private String name;

    @Schema(description = "应用年度")
    private LocalDateTime year;

    @Schema(description = "发布状态，0 未发布 1 已发布")
    private Integer pushState;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程id")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;
}
