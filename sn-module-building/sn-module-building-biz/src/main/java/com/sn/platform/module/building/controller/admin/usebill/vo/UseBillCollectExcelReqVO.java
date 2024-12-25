package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产领用退库管理导出 Request VO")
@Data
@ToString(callSuper = true)
public class UseBillCollectExcelReqVO {

    @Schema(description = "领用编号")
    @ExcelProperty("领用编号")
    private String useNumber;
    /**
     * 领用人/退库人名字
     */
    @Schema(description = "领用人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("领用人")
    private String useUserName;

    @Schema(description = "领用日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ExcelProperty("领用日期")
    private LocalDateTime useTime;
    @Schema(description = "情况说明")
    @ExcelProperty("情况说明")
    private String remarks;
    /**
     * 资产数量
     */
    @Schema(description = "资产数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("资产数量")
    private Integer numbers;

    @Schema(description = "审批状态")
    @ExcelProperty("审批状态")
    private String statusName;
    /**
     * 登记人
     */
    @Schema(description = "申请人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("申请人")
    private String creatorName;

    @Schema(description = "申请时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ExcelProperty("申请时间")
    private LocalDateTime createTime;

}