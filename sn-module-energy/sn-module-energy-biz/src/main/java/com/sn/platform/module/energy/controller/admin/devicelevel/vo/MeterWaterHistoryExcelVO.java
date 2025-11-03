package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 历史抄表管理 Excel VO
 *
 * @author 广西文船
 */
@Data
@ColumnWidth(20)
public class MeterWaterHistoryExcelVO {

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("第三方标识")
    private String thirdId;

    @ExcelProperty("安装位置")
    private String spaceName;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("开始抄表时间")
    private String startTime;

    @ExcelProperty("结束抄表时间")
    private String endTime;

//    @ExcelProperty("开始采集读数")
//    private BigDecimal startTotal;

    @ExcelProperty("结束采集读数")
    private BigDecimal endTotal;

    @ExcelProperty("使用量(m³)")
    private BigDecimal value;
}
