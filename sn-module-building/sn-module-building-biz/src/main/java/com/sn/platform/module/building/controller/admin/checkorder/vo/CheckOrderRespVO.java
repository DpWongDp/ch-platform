package com.sn.platform.module.building.controller.admin.checkorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产盘点工单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckOrderRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20138")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "巡更编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("巡更编号")
    private String orderNumber;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("计划名称")
    private String planName;

    @Schema(description = "任务开始时间")
    @ExcelProperty("任务开始时间")
    private LocalDateTime completeStartTime;

    @Schema(description = "任务结束时间")
    @ExcelProperty("任务结束时间")
    private LocalDateTime completeEndTime;
    /**
     * 任务执行开始时间
     */
    private LocalDateTime taskStartTime;
    /**
     * 任务执行结束时间
     */
    private LocalDateTime taskEndTime;
    @Schema(description = "处理人", example = "32175")
    @ExcelProperty("处理人")
    private Long userId;

    @Schema(description = "处理人名字", example = "张三")
    @ExcelProperty("处理人名字")
    private String userName;

    @Schema(description = "状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)", example = "1")
    @ExcelProperty("状态(0:未开始,1:处理中,2:已完成,3:已过期,4:已取消)")
    private Integer status;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "bpm编号", example = "27002")
    @ExcelProperty("bpm编号")
    private String instanceId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "应盘点资产")
    @ExcelProperty("应盘点资产")
    private Integer patrolAssetsTotal;

    @Schema(description = "已盘点资产")
    @ExcelProperty("已盘点资产")
    private Integer patrolledAssetsTotal;

    @Schema(description = "待盘点资产")
    @ExcelProperty("待盘点资产")
    private Integer pendingPatrolAssetsTotal;

    @Schema(description = "完成率")
    @ExcelProperty("完成率")
    private Integer completionRate;
}