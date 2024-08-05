package com.sn.platform.module.energy.controller.admin.analysisprocess.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 工艺能耗统计 Excel VO
 *
 * @author ZHH
 */
@Data
public class AnalysisWorkmanShipExcelVO {

    @ExcelProperty("计量时间")
    private String measureTime;

    @ExcelProperty("工程名称")
    private String projectName;

    @ExcelProperty(value ="关联工艺", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.PROCESS_TYPE)
    private Integer processType;

    @ExcelProperty("累计用气量(m³)")
    private BigDecimal totalGas;

    @ExcelProperty("累计用水量(t)")
    private BigDecimal totalWater;

    @ExcelProperty("累计用电量(kwh)")
    private BigDecimal totalElect;

    @ExcelProperty("累计电费(万元)")
    private BigDecimal totalElectFee;

    @ExcelProperty("累计水费(万元)")
    private BigDecimal totalWaterFee;

    @ExcelProperty("累计气费(万元)")
    private BigDecimal totalGasFee;

    @ExcelProperty("累计总费用(万元)")
    private BigDecimal totalFee;

    @ExcelProperty("累计碳排放（tCO2e）")
    private BigDecimal totalCarbon;

}
