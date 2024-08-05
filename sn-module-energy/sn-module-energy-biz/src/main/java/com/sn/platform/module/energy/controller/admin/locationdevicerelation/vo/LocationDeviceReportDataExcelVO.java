package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <h1>导出 VO</h1>
 * @author laona
 * @since 2024-05-24
 */
@Data
public class LocationDeviceReportDataExcelVO {
    /**
     * 区域名称
     */
    @ExcelProperty("区域名称")
    private String locationName;
    /**
     * 统计时间
     */
    @ExcelProperty("统计时间")
    private String statisticTime;
    /**
     * 当前读数
     */
    @ExcelProperty("当前读数")
    private BigDecimal currentTotal;
    /**
     * 用量
     */
    @ExcelProperty("用量")
    private BigDecimal value;
    /**
     * 费用
     */
    @ExcelProperty("费用")
    private BigDecimal cost;
    /**
     * 用量占比
     */
    @ExcelProperty("用量占比")
    private BigDecimal valueRate;
    /**
     * 费用占比
     */
    @ExcelProperty("费用占比")
    private BigDecimal costValue;
}
