package com.sn.platform.module.building.controller.admin.patrolorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 资产巡更工单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PatrolOrderRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "27188")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "巡检编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("巡检编号")
    private String orderNumber;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("计划名称")
    private String planName;
    @Schema(description = "巡更报告", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("巡更报告")
    private String reportInfo;
    @Schema(description = "任务计划开始时间")
    @ExcelProperty("任务计划开始时间")
    private LocalDateTime completeStartTime;

    @Schema(description = "任务计划结束时间")
    @ExcelProperty("任务计划结束时间")
    private LocalDateTime completeEndTime;

    @Schema(description = "处理人", example = "28575")
    @ExcelProperty("处理人")
    private Long userId;

    @Schema(description = "处理人名字", example = "芋艿")
    @ExcelProperty("处理人名字")
    private String userName;

    @Schema(description = "bpm编号", example = "芋艿")
    @ExcelProperty("bpm编号")
    private String instanceId;
    @Schema(description = "状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)", example = "1")
    @ExcelProperty("状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)")
    private Integer status;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;
    @Schema(description = "任务开始时间")
    @ExcelProperty("任务开始时间")
    private LocalDateTime taskStartTime;

    @Schema(description = "任务结束时间")
    @ExcelProperty("任务结束时间")
    private LocalDateTime taskEndTime;
    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "关联的设备列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("关联的设备列表")
    private List<PatrolOrderDeviceDO> patrolOrderDeviceDOList;

    @Schema(description = "应巡更资产")
    @ExcelProperty("应巡更资产")
    private Integer patrolAssetsTotal;

    @Schema(description = "已巡更资产")
    @ExcelProperty("已巡更资产")
    private Integer patrolledAssetsTotal;

    @Schema(description = "待巡更资产")
    @ExcelProperty("待巡更资产")
    private Integer pendingPatrolAssetsTotal;

    @Schema(description = "完成率")
    @ExcelProperty("完成率")
    private Integer completionRate;
    @Schema(description = "上报异常")
    @ExcelProperty("上报异常")
    private Integer reportExceptionsTotal;
}