package com.sn.platform.module.building.controller.admin.patrolorderdevice.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产计划设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PatrolOrderDeviceRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "20994")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "计划编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4100")
    @ExcelProperty("计划编号")
    private Long orderId;

    @Schema(description = "巡更资产id", requiredMode = Schema.RequiredMode.REQUIRED, example = "9034")
    @ExcelProperty("巡更资产id")
    private String propertyId;

    @Schema(description = "开始执行时间")
    @ExcelProperty("开始执行时间")
    private LocalDateTime startTime;

    @Schema(description = "结束执行时间")
    @ExcelProperty("结束执行时间")
    private LocalDateTime endTime;

    @Schema(description = "状态(0:未巡更,1:正常,2:异常)", example = "2")
    @ExcelProperty("状态(0:未巡更,1:正常,2:异常)")
    private Integer status;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "资产", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产")
    private AccountDO accountDO;
}