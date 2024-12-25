package com.sn.platform.module.building.controller.admin.patrolorder.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产巡更工单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderPageReqVO extends PageParam {

    @Schema(description = "巡检编号")
    private String orderNumber;

    @Schema(description = "计划名称", example = "张三")
    private String planName;

    @Schema(description = "任务计划开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeStartTime;

    @Schema(description = "任务计划结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeEndTime;
    @Schema(description = "任务开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] taskStartTime;

    @Schema(description = "任务结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] taskEndTime;
    @Schema(description = "处理人", example = "28575")
    private Long userId;

    @Schema(description = "处理人名字", example = "芋艿")
    private String userName;

    @Schema(description = "状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)", example = "1")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;
    @Schema(description = "巡检编号")
    private Long propertyId;
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}