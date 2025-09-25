package com.sn.platform.module.building.controller.admin.account.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@Accessors(chain = false)
@Schema(description = "管理后台 - 资产台账导出管理 Response VO")
public class AccountTemplateExcelRespVO {

    @ExcelProperty(value = "资产编码*", index = 0)
    private String propertyCode;

    @ExcelProperty(value = "资产名称*", index = 1)
    private String propertyName;

    @ExcelProperty(value = "资产品类*", index = 2)
    private String propertyTypeName;

    @ExcelProperty(value = "配置", index = 3)
    private String configName;

    @ExcelProperty(value = "原值", index = 4)
    private String originalValue;

    @ExcelProperty(value = "采购日期", index = 5)
    private String purchaseTime;

    @ExcelProperty(value = "保修期(月)", index = 6)
    private Integer warrantyTime;

    @ExcelProperty(value = "最小残值",index = 7)
    private BigDecimal lowerSalvageValue;

    @ExcelProperty(value = "摊销时间(月)",index = 8)
    private Integer amortizationTime;

    @ExcelProperty(value = "选件描述", index = 9)
    private String remarks;

    @ExcelProperty(value = "挂账人账号", index = 10)
    private String userName;

    @ExcelProperty(value = "是否是原始资产*(0:否;1:是)",index = 11)
    private String originalAccount;

    /**
     * 供应商
     */
    @ExcelProperty(value = "供应商",index = 12)
    private String supplier;

    /**
     * 制造商
     */
    @ExcelProperty(value = "制造商",index = 13)
    private String manufacturer;

    /**
     * 备件号
     */
    @ExcelProperty(value = "备件号",index = 14)
    private String sparePartNumber;


}