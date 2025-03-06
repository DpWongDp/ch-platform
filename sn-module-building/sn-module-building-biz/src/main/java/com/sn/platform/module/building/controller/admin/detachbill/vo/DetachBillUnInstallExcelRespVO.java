package com.sn.platform.module.building.controller.admin.detachbill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 资产拆卸管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DetachBillUnInstallExcelRespVO {

    @Schema(description = "安装编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("拆卸编号")
    private String installNumber;

    @Schema(description = "拆卸类型", example = "2")
    @ExcelProperty("拆卸类型")
    private String installTypeName;

    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "拆卸日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("拆卸日期")
    @DateTimeFormat(FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime storeTime;

    @Schema(description = "登记人")
    @ExcelProperty("登记人")
    private String creatorName;

    @Schema(description = "登记时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("登记时间")
    private LocalDateTime createTime;
}