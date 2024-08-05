package com.sn.platform.module.risk.controller.admin.inspectplantask.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 检查计划任务分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InspectPlanTaskPageReqVO extends PageParam {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "计划编号", example = "9915")
    private Long planId;

    @Schema(description = "年")
    private Integer yearNum;

    @Schema(description = "月")
    private Integer monthNum;

    @Schema(description = "日")
    private Integer dayNum;

    @Schema(description = "时")
    private Integer hourNum;

    @Schema(description = "分")
    private Integer minuteNum;

    @Schema(description = "秒")
    private Integer secondNum;

    @Schema(description = "时间格式化(yyyyMMddHHmmss)")
    private Long timeNum;

    @Schema(description = "定时任务ID", example = "24268")
    private Long jobId;

    @Schema(description = "生成记录ID列表", example = "3588")
    private String recordId;

    @Schema(description = "状态(0未操作，1已经生成记录)")
    private Integer state;

}
