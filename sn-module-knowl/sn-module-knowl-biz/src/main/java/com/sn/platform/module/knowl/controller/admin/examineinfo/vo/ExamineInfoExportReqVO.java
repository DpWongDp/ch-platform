package com.sn.platform.module.knowl.controller.admin.examineinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 培训考试计划 Excel 导出 Request VO，参数和 ExamineInfoPageReqVO 是一致的")
@Data
public class ExamineInfoExportReqVO {

    @Schema(description = "考试名称", example = "赵六")
    private String name;

    @Schema(description = "考试类型", example = "1")
    private Integer type;

    @Schema(description = "考试开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startTime;

    @Schema(description = "考试结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "组织部门Id", example = "206")
    private Long deptId;

    @Schema(description = "试卷Id", example = "17100")
    private Long papersId;

    @Schema(description = "发布状态，0未发布 1已发布 ")
    private Integer publishState;

    @Schema(description = "考核状态，0未开始 1进行中 2已结束")
    private Integer examineState;

    @Schema(description = "考试总人数")
    private Integer peopleTotal;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
