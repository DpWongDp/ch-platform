package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 资产退库批量导出 Response VO")
@Data
@ToString(callSuper = true)
public class UseBillUnCollectExcelRespVO {

    @Schema(description = "退库编号")
    @ExcelProperty("退库编号")
    private String useNumber;

    @Schema(description = "退库人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("退库人")
    private String useUserName;

    @Schema(description = "退库日期")
    @ExcelProperty(value = "退库日期")
    @DateTimeFormat(FORMAT_YEAR_MONTH_DAY)
    private LocalDateTime useTime;

    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "资产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "登记人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("登记人")
    private String creatorName;

    @Schema(description = "登记时间")
    @ExcelProperty("登记时间")
    private LocalDateTime createTime;

}