package com.sn.platform.module.maintenance.controller.admin.patrolorder.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 巡检工单记录管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PatrolOrderPageReqVO extends PageParam {

    @Schema(description = "计划id", example = "5772")
    private Long planId;

    @Schema(description = "工单编号")
    private String orderCode;

    @Schema(description = "名称", example = "李四")
    private String name;

    @Schema(description = "巡检完整开始时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] completeStartTime;

    @Schema(description = "巡检完整结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime completeEndTime;

    @Schema(description = "检查周期 参见系统参数")
    private String maintenanceCycle;

    @Schema(description = "当前处理人id", example = "2576")
    private Long userId;

    @Schema(description = "状态 系统参数maintenanceOrderStatus", example = "1")
    private Integer status;
    @Schema(description = "状态 系统参数maintenanceOrderStatus(app端未处理列表)", example = "1")
    private Integer orderStatus;
    @Schema(description = "bpm编号", example = "13685")
    private String instanceId;
    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    @Schema(description = "工单类型", example = "李四")
    private Integer  orderType;

    @Schema(description = "设备ID", example = "12100")
    private String deviceId;
    
    @Schema(description = "0待办 2已办", example = "2")
    private Integer type;

    private List<Integer> statusList;
}
