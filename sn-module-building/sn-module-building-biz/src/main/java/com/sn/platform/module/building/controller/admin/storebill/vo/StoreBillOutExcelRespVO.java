package com.sn.platform.module.building.controller.admin.storebill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 资产出库管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StoreBillOutExcelRespVO {

    @Schema(description = "出库单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出库单号")
    private String storeNumber;

    @Schema(description = "出库类型", example = "1")
    @ExcelProperty("出库类型")
    private String storageTypeName;

    @Schema(description = "领用编号", example = "王五")
    @ExcelProperty("领用编号")
    private String useBillCode;

    @Schema(description = "出库日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("出库日期")
    @DateTimeFormat(FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime storeTime;

    @Schema(description = "经办人")
    @ExcelProperty("经办人")
    private String creatorName;

    @Schema(description = "经办时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("经办时间")
    private LocalDateTime createTime;
}