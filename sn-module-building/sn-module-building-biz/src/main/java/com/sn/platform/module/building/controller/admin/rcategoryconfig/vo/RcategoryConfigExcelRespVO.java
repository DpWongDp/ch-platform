package com.sn.platform.module.building.controller.admin.rcategoryconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 资产品类导出管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RcategoryConfigExcelRespVO {

    @Schema(description = "品类编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("品类编号")
    private String rcategoryCode;

    @Schema(description = "品类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("品类名称")
    private String rcategoryName;

    @Schema(description = "资产类型名字", example = "赵六")
    @ExcelProperty("资产类型名字")
    private String typeName;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计量单位")
    private String unit;

    @Schema(description = "安全库存上限")
    @ExcelProperty("安全库存上限")
    private Integer inventoryUpLimit;

    @Schema(description = "安全库存下限")
    @ExcelProperty("安全库存下限")
    private Integer inventoryLowerLimit;

    @Schema(description = "当前库存")
    @ExcelProperty("当前库存")
    private Integer currentInventory;

    @Schema(description = "是否有折旧方案(0:否;1:是)")
    @ExcelProperty("是否有折旧方案")
    private Integer hasDepreciationScheme;
}