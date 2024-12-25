package com.sn.platform.module.building.controller.admin.account.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - 资产台账导出管理 Response VO")
public class AccountTemplateExcelRespVO {

    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value ="资产编号",index = 0)
    private String propertyCode;
    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty(value ="资产名称",index = 1)
    private String propertyName;
    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    @NotNull(message = "资产品类不能为空")
    @ExcelProperty(value ="资产品类",index = 2)
    private String propertyTypeName;

    @Schema(description = "配置", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty(value ="配置",index = 3)
    private String configName;

    @Schema(description = "原值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value ="原值",index = 4)
    private String originalValue;

    @Schema(description = "采购日期")
    @ExcelProperty(value ="采购日期",index = 5)
    private String purchaseTime;

    @Schema(description = "保修期(月)")
    @ExcelProperty(value ="保修期(月)",index = 6)
    private Integer warrantyTime;
    @Schema(description = "选件描述")
    @ExcelProperty(value ="选件描述",index = 7)
    private String remarks;
    @Schema(description = "挂账人账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    @ExcelProperty(value ="挂账人账号",index = 8)
    private String userName;

    public String getPropertyCode() {
        return propertyCode;
    }

    public Integer getWarrantyTime() {
        return warrantyTime;
    }

    public String getPurchaseTime() {
        return purchaseTime;
    }

    public String getConfigName() {
        return configName;
    }

    public String getOriginalValue() {
        return originalValue;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public String getPropertyTypeName() {
        return propertyTypeName;
    }

    public String getRemarks() {
        return remarks;
    }

    public String getUserName() {
        return userName;
    }

    public void setConfigName(String configName) {
        this.configName = configName;
    }

    public void setOriginalValue(String originalValue) {
        this.originalValue = originalValue;
    }

    public void setPropertyCode(String propertyCode) {
        this.propertyCode = propertyCode;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public void setPropertyTypeName(String propertyTypeName) {
        this.propertyTypeName = propertyTypeName;
    }

    public void setPurchaseTime(String purchaseTime) {
        this.purchaseTime = purchaseTime;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setWarrantyTime(Integer warrantyTime) {
        this.warrantyTime = warrantyTime;
    }

}