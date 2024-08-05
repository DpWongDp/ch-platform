package com.sn.platform.module.knowl.controller.admin.examineinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 培训考试计划 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ExamineInfoBaseVO {

    @Schema(description = "考试名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "考试名称不能为空")
    private String name;

    @Schema(description = "考试类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "考试类型不能为空")
    private Integer type;

    @Schema(description = "考试开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "考试开始时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime startTime;

    @Schema(description = "考试结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "考试结束时间不能为空")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime endTime;

    @Schema(description = "考试时限(单位:分钟)")
    private Integer timeLimit;

    @Schema(description = "组织部门Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "206")
    @NotNull(message = "组织部门Id不能为空")
    private Long deptId;

    @Schema(description = "组织部门名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "206")
    @NotNull(message = "组织部门名称不能为空")
    private String deptName;

    @Schema(description = "是否为内部员工，0否 1是")
    private Integer employee;

    @Schema(description = "试卷Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17100")
    @NotNull(message = "试卷Id不能为空")
    private Long papersId;

    @Schema(description = "发布状态，0未发布 1已发布 ")
    private Integer publishState;

    @Schema(description = "考核状态，0未开始 1进行中 2已结束")
    private Integer examineState;

    @Schema(description = "考试总人数")
    private Integer peopleTotal;

}
