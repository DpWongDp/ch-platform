package com.sn.platform.module.building.controller.admin.checkplan.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 盘点计划 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckPlanRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "12113")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "计划名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("计划名称")
    private String planName;

    @Schema(description = "cron表达式", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("cron表达式")
    private String cronString;

    @Schema(description = "有效开始时间")
    @ExcelProperty("有效开始时间")
    private LocalDateTime periodStartTime;

    @Schema(description = "有效结束时间")
    @ExcelProperty("有效结束时间")
    private LocalDateTime periodEndTime;
    @Schema(description = "有效开始时间(字符串)")
    private String periodStringStartTime;

    @Schema(description = "有效结束时间(字符串)")
    private String periodStringEndTime;
    @Schema(description = "检查周期(property_cycle_type)")
    @ExcelProperty("检查周期(property_cycle_type)")
    private Long patrolCycle;

    @Schema(description = "有限时长")
    @ExcelProperty("有限时长")
    private Integer periodOrderTime;

    @Schema(description = "生成时长")
    @ExcelProperty("生成时长")
    private Integer produceOrderTime;

    @Schema(description = "状态", example = "2")
    @ExcelProperty("状态")
    private Long status;

    @Schema(description = "是否自动派单(0:未选执行人。1:已选执行人)", example = "1")
    @ExcelProperty("是否自动派单(0:未选执行人。1:已选执行人)")
    private Long patrolStatus;

    @Schema(description = "执行人", example = "14469")
    @ExcelProperty("执行人")
    private Long planUserId;

    @Schema(description = "周期值")
    @ExcelProperty("周期值")
    private Integer cycleValue;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "资产列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产列表")
    private List<AccountDO> accountDOList;
}