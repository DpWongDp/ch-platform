package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 培训计划更新 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainInfoUpdateReqVO extends TrainInfoBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18568")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "培训学员Ids", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> userIds;

    @Schema(description = "考试名称", example = "赵六")
    private String papersName;

    @Schema(description = "考试类型", example = "1")
    private Integer papersType;

    @Schema(description = "考试时限(单位:分钟)")
    private Integer timeLimit;

    @Schema(description = "考试开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime papersStartTime;

    @Schema(description = "考试结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime papersEndTime;

    @Schema(description = "试卷Id", example = "17100")
    private Long papersId;

}
