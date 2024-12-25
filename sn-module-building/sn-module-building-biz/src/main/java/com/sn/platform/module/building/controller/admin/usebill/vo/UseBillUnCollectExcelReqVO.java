package com.sn.platform.module.building.controller.admin.usebill.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 资产领用退库管理分页 Request VO")
@Data
@ToString(callSuper = true)
public class UseBillUnCollectExcelReqVO  {

    @Schema(description = "退库编号")
    @ExcelProperty("退库编号")
    private String useNumber;
    /**
     * 领用人/退库人名字
     */
    @Schema(description = "退库人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("退库人")
    private String useUserName;

    @Schema(description = "退库日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ExcelProperty("退库日期")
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


    /**
     * 登记人
     */
    @Schema(description = "登记人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("登记人")
    private String creatorName;

    @Schema(description = "登记时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    @ExcelProperty("登记时间")
    private LocalDateTime createTime;

}