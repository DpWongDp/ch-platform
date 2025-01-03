package com.sn.platform.module.building.controller.admin.account.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "管理后台 - 资产台账导出管理 Response VO")
public class AccountTemplateExcelRespVO {

    @Schema(description = "资产编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "资产编号", index = 0)
    private String propertyCode;
    @Schema(description = "资产名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty(value = "资产名称", index = 1)
    private String propertyName;
    @Schema(description = "资产品类", requiredMode = Schema.RequiredMode.REQUIRED, example = "9462")
    @NotNull(message = "资产品类不能为空")
    @ExcelProperty(value = "资产品类", index = 2)
    private String propertyTypeName;

    @Schema(description = "配置", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty(value = "配置", index = 3)
    private String configName;

    @Schema(description = "原值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "原值", index = 4)
    private String originalValue;

    @Schema(description = "采购日期")
    @ExcelProperty(value = "采购日期", index = 5)
    private String purchaseTime;

    @Schema(description = "保修期(月)")
    @ExcelProperty(value = "保修期(月)", index = 6)
    private Integer warrantyTime;

    @Schema(description = "最小残值(保留两位小数)")
    @ExcelProperty(value = "最小残值(保留两位小数)", index = 7)
    private BigDecimal lowerSalvageValue;

    @Schema(description = "摊销时间(月)")
    @ExcelProperty(value = "摊销时间(月)", index = 8)
    private Integer amortizationTime;

    @Schema(description = "选件描述")
    @ExcelProperty(value = "选件描述", index = 9)
    private String remarks;
    @Schema(description = "挂账人账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25221")
    @ExcelProperty(value = "挂账人账号", index = 10)
    private String userName;
}