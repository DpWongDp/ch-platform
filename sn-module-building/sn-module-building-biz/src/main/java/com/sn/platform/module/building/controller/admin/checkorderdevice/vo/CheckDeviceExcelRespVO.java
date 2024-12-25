package com.sn.platform.module.building.controller.admin.checkorderdevice.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 资产盘点设备 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CheckDeviceExcelRespVO {

    /**
     * 资产编号
     */
    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("资产编号")
    private String propertyCode;
    /**
     * 资产名称
     */
    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("资产名称")
    private String propertyName;
    /**
     * 位置
     */
    @Schema(description = "位置", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("位置")
    private String spaceName;
    /**
     * 品牌
     */
    @Schema(description = "品牌", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("品牌")
    private String brand;
    /**
     * 规格型号
     */
    @Schema(description = "规格型号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("规格型号")
    private String specificationModel;

    /**
     * RFID编号code
     */
    @Schema(description = "RFID编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "13691")
    @ExcelProperty("RFID编号")
    private String rfidCode;
    @Schema(description = "状态(0:待盘,1:正常,2:盘盈,3:盘亏)", example = "2")
    @ExcelProperty("状态(0:待盘,1:正常,2:盘盈,3:盘亏)")
    private String statusName;
    @Schema(description = "结果描述")
    @ExcelProperty("结果描述")
    private String remarks;
}