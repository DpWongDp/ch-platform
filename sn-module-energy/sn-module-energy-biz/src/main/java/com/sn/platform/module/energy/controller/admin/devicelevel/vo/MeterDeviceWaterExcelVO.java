package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 实时抄表管理 水表Excel VO
 *
 * @author 广西文船
 */
@Data
@ColumnWidth(20)
public class MeterDeviceWaterExcelVO {

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("父节点名称")
    private String parentName;

    @ExcelProperty("安装位置")
    private String spaceName;

    @ExcelProperty("第三方标识")
    private String deviceCode;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("抄表时间")
    private LocalDateTime collectionTime;

    @ExcelProperty("水表读数(m³)")
    private BigDecimal total;
}
