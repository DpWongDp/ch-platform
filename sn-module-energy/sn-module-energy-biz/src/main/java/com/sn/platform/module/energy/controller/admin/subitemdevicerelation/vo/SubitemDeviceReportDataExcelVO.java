package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>分项用能报表数据 Excel VO</h1>
 * @author laona
 * @since 2024-05-31
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class SubitemDeviceReportDataExcelVO implements Serializable {
    /**
     * 名称
     */
    @ExcelProperty("名称")
    private String name;
    /**
     * 统计时间
     */
    @ExcelProperty("统计时间")
    private String statisticTime;
    /**
     * 当前读数
     */
//    @ExcelProperty("当前读数(kwh)")
//    private BigDecimal currentTotal;
    /**
     * 用量
     */
    @ExcelProperty("用量(kwh)")
    private BigDecimal valueTotal;
    /**
     * 费用
     */
    @ExcelProperty("费用(￥)")
    private BigDecimal costTotal;
    /**
     * 用量占比
     */
    @ExcelProperty("用量占比(%)")
    private BigDecimal valueRate;
    /**
     * 费用占比
     */
    @ExcelProperty("费用占比(%)")
    private BigDecimal costRate;
    
    public SubitemDeviceReportDataExcelVO ofDefaultVO() {
        return SubitemDeviceReportDataExcelVO.of(
                StrUtil.EMPTY,
                StrUtil.EMPTY,
//                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );
    }
    
    public static SubitemDeviceReportDataExcelVO ofDefaultVO(String name) {
        return SubitemDeviceReportDataExcelVO.of(
                name,
                StrUtil.EMPTY,
//                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );
    }
}
