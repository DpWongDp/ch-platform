package com.sn.platform.module.building.controller.admin.scrapbill.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产报废报丢转移管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScrapBillOrderRespVO {


    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("编号")
    private String useNumber;

    @Schema(description = "登记类型")
    @ExcelProperty("登记类型")
    private String scrapTypeName;

    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;

    @Schema(description = "资产数量")
    @ExcelProperty("资产数量")
    private Integer numbers;
    
    @Schema(description = "申请人")
    @ExcelProperty("申请人")
    private String creatorName;

    @Schema(description = "申请时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请时间")
    private LocalDateTime createTime;

    @Schema(description = "申请状态")
    @ExcelProperty("申请状态")
    private String statusName;
}