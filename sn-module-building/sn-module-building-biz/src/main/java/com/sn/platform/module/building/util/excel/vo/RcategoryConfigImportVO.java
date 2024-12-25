package com.sn.platform.module.building.util.excel.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 资产品类管理 Response VO")
@Data
@ExcelIgnoreUnannotated
public class RcategoryConfigImportVO {

    @Schema(description = "品类编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("品类编号")
    private String rcategoryCode;

    @Schema(description = "品类名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("品类名称")
    private String rcategoryName;

    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("资产名称")
    private String propertyName;

    @Schema(description = "资产类型编号", example = "赵六")
    @ExcelProperty("资产类型编号")
    private String typeCode;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "规格型号")
    @ExcelProperty("规格型号")
    private String specificationModel;

    @Schema(description = "安全库存上限")
    @ExcelProperty("安全库存上限")
    private Integer inventoryUpLimit;

    @Schema(description = "安全库存下限")
    @ExcelProperty("安全库存下限")
    private Integer inventoryLowerLimit;

    @Schema(description = "计量单位", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计量单位")
    private String unit;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remarks;

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public Integer getInventoryLowerLimit() {
        return inventoryLowerLimit;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Integer getInventoryUpLimit() {
        return inventoryUpLimit;
    }

    public String getBrand() {
        return brand;
    }

    public String getRcategoryCode() {
        return rcategoryCode;
    }

    public String getRcategoryName() {
        return rcategoryName;
    }

    public String getSpecificationModel() {
        return specificationModel;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getUnit() {
        return unit;
    }

    public void setInventoryLowerLimit(Integer inventoryLowerLimit) {
        this.inventoryLowerLimit = inventoryLowerLimit;
    }

    public void setInventoryUpLimit(Integer inventoryUpLimit) {
        this.inventoryUpLimit = inventoryUpLimit;
    }

    public void setRcategoryCode(String rcategoryCode) {
        this.rcategoryCode = rcategoryCode;
    }

    public void setRcategoryName(String rcategoryName) {
        this.rcategoryName = rcategoryName;
    }

    public void setSpecificationModel(String specificationModel) {
        this.specificationModel = specificationModel;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
