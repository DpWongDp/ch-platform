package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 电表,水表,气表区域用能 Excel VO
 *
 * @author tester11
 */
@Data
@ColumnWidth(18)
public class MeteringDeviceExcelVO {

    @ExcelProperty("重点设备名称")
    private String deviceName;

    @ExcelProperty("采集时间")
    private String startTime;
    @ExcelProperty("使用量(kwh)")
    private BigDecimal value;
}
