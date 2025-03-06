package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产领用批量导出 Request VO")
@Data
@ToString(callSuper = true)
public class UseBillCollectExcelRespVO {

    @Schema(description = "领用编号")
    @ExcelProperty("领用编号")
    private String useNumber;

    @Schema(description = "领用人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("领用人")
    private String useUserName;

    @Schema(description = "领用日期")
    @DateTimeFormat(FORMAT_YEAR_MONTH_DAY)
    @ExcelProperty("领用日期")
    private LocalDateTime useTime;

    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "资产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "审批状态")
    @ExcelProperty("审批状态")
    private String statusName;

    @Schema(description = "申请人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请人")
    private String creatorName;

    @Schema(description = "申请时间")
    @DateTimeFormat(FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ExcelProperty("申请时间")
    private LocalDateTime createTime;

}