package com.sn.platform.module.building.controller.admin.storebill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 资产入库管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreBillExcelRespVO {

    @Schema(description = "入库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入库单号")
    private String storeNumber;

    @Schema(description = "入库类型", example = "1")
    @ExcelProperty("入库类型")
    private String storageTypeName;

    @Schema(description = "入库仓库", example = "王五")
    @ExcelProperty("入库仓库")
    private String storageStoreName;

    @Schema(description = "入库时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("入库时间")
    @DateTimeFormat(FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime storeTime;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String creatorName;

    @Schema(description = "经办时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("经办时间")
    private LocalDateTime createTime;
}