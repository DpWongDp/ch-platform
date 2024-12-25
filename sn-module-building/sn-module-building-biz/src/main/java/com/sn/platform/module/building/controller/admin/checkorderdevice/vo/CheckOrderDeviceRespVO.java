package com.sn.platform.module.building.controller.admin.checkorderdevice.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产盘点设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckOrderDeviceRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "计划编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("计划编号")
    private Long orderId;

    @Schema(description = "巡更资产id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10112")
    @ExcelProperty("巡更资产id")
    private String propertyId;

    @Schema(description = "开始执行时间")
    @ExcelProperty("开始执行时间")
    private LocalDateTime startTime;

    @Schema(description = "结束执行时间")
    @ExcelProperty("结束执行时间")
    private LocalDateTime endTime;

    @Schema(description = "状态(0:待盘,1:正常,2:盘盈,3:盘亏)", example = "2")
    @ExcelProperty("状态(0:待盘,1:正常,2:盘盈,3:盘亏)")
    private Integer status;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @Schema(description = "盘点任务", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("盘点任务")
    private CheckOrderDO checkOrderDO;
    @Schema(description = "资产信息", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产信息")
    private AccountDO accountDO;
    /**
     * 状态(是否盘点 0:否,1:是)
     */
    @Schema(description = "是否盘点 0:否,1:是", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否盘点 0:否,1:是")
    private Integer checkStatus;
}