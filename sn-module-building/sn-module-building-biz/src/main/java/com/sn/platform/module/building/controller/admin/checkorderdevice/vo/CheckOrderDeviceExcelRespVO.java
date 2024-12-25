package com.sn.platform.module.building.controller.admin.checkorderdevice.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产盘点导出 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckOrderDeviceExcelRespVO {

    /**
     * 任务编号
     */
    @Schema(description = "任务编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("任务编号")
    private String orderNumber;
    @Schema(description = "任务名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("任务名称")
    private String orderNumberName;
    @Schema(description = "任务开始时间")
    @ExcelProperty("任务开始时间")
    private LocalDateTime startTime;

    @Schema(description = "任务结束时间")
    @ExcelProperty("任务结束时间")
    private LocalDateTime endTime;
    /**
     * 资产编号
     */
    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("资产编号")
    private String propertyCode;

    /**
     * 资产名称
     */
    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("资产名称")
    private String propertyName;


    /**
     * 资产类型名字
     */
    @Schema(description = "资产类型名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("资产类型")
    private String typeName;
    /**
     * 品牌
     */
    @Schema(description = "品牌", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("品牌")
    private String brand;
    /**
     * 规格型号
     */
    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("规格型号")
    private String specificationModel;
    /**
     * 位置
     */
    @Schema(description = "位置", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("位置")
    private String spaceName;
    /**
     * RFID编号code
     */
    @Schema(description = "RFID编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3006")
    @ExcelProperty("RFID编号")
    private String rfidCode;
    @Schema(description = "盘点状态", example = "2")
    @ExcelProperty("盘点状态")
    private String statusName;
}