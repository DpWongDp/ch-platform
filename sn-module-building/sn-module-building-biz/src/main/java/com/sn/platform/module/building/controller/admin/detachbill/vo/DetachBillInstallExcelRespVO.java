package com.sn.platform.module.building.controller.admin.detachbill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产安装管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DetachBillInstallExcelRespVO {

    @Schema(description = "安装编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安装编号")
    private String installNumber;

    @Schema(description = "安装类型", example = "2")
    @ExcelProperty("安装类型")
    private String installTypeName;
    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;
    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "安装日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("安装日期")
    private LocalDateTime storeTime;

    @Schema(description = "登记人")
    @ExcelProperty("登记人")
    private String creatorName;
    @Schema(description = "登记时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("登记时间")
    private LocalDateTime createTime;
}