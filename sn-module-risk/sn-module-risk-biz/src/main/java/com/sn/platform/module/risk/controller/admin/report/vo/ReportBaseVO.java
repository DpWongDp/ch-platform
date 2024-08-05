package com.sn.platform.module.risk.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

/**
 * 风险评估报告 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ReportBaseVO {

    @Schema(description = "评估报告名称", example = "赵六")
    @NotEmpty(message = "评估报告名称不能为空")
    private String name;

    @Schema(description = "应用年度")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @NotNull(message = "应用年度不能为空")
    private LocalDateTime year;

    @Schema(description = "发布状态，0 未发布 1 已发布")
    private Integer pushState;

    @Schema(description = "流程id")
    private String instanceId;

    @Schema(description = "流程状态")
    private Integer state;

}
