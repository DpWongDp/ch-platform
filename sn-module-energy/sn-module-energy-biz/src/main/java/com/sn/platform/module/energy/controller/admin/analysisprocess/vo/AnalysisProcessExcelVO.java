package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 产品、工艺能耗统计 Excel VO
 *
 * @author ZHH
 */
@Data
public class AnalysisProcessExcelVO {

    @ExcelProperty("计量时间")
    private String measureTime;

    @ExcelProperty(value ="物量类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.QUANTITY_TYPE)
    private Integer quantityType;

    @ExcelProperty(value ="关联工艺", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.PROCESS_TYPE)
    private Integer processType;

    @ExcelProperty("实际产量")
    private String actualProduct;

    @ExcelProperty("单位碳排放（tCO2e）")
    private BigDecimal unitCarbon;

    @ExcelProperty("单位用电量")
    private BigDecimal unitElect;

    @ExcelProperty("单位用水量")
    private BigDecimal unitWater;

    @ExcelProperty("单位用气量")
    private BigDecimal unitGas;

    @ExcelProperty("累计总费用(万元)")
    private BigDecimal totalFee;

    @ExcelProperty("累计电费(万元)")
    private BigDecimal totalElectFee;

    @ExcelProperty("累计水费(万元)")
    private BigDecimal totalWaterFee;

    @ExcelProperty("累计气费(万元)")
    private BigDecimal totalGasFee;

    @ExcelProperty("单位电费")
    private BigDecimal unitElectFee;

    @ExcelProperty("单位水费")
    private BigDecimal unitWaterFee;

    @ExcelProperty("单位气费")
    private BigDecimal unitGasFee;

    @ExcelProperty("累计碳排放（tCO2e）")
    private BigDecimal totalCarbon;

    @ExcelProperty("累计用气量(m³)")
    private BigDecimal totalGas;

    @ExcelProperty("累计用水量(t)")
    private BigDecimal totalWater;

    @ExcelProperty("累计用电量(kwh)")
    private BigDecimal totalElect;

    @ExcelProperty("工程名称")
    private String projectName;

}
