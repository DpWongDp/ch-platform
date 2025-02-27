package com.sn.platform.module.building.controller.admin.depreciationscheme.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 资产折旧方案 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DepreciationSchemeRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11350")
    @ExcelProperty("主键ID")
    private String id;

    @Schema(description = "方案名称", example = "赵六")
    @ExcelProperty("方案名称")
    private String name;

    @Schema(description = "首次折旧时间(0采购登记当月，1采购登记次月)")
    @ExcelProperty("首次折旧时间(0采购登记当月，1采购登记次月)")
    private Integer firstTimeDepreciation;

    @Schema(description = "折旧率(百分数值，默认0)")
    @ExcelProperty("折旧率(百分数值，默认0)")
    private BigDecimal rate;

    @Schema(description = "使用品类编码(逗号分割)")
    @ExcelProperty("使用品类编码(逗号分割)")
    private String categoryCode;

    @Schema(description = "使用品类名称(逗号分割)")
    @ExcelProperty("使用品类名称(逗号分割)")
    private String categoryName;

    @Schema(description = "是否启用")
    @ExcelProperty("是否启用")
    private Integer enabled;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

}