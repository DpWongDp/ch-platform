package com.sn.platform.module.energy.controller.admin.warningconfigdevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用能预警配置设备关联 Excel VO
 *
 * @author 广西文船
 */
@Data
public class WarningConfigDeviceExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("预警配置id")
    private String warningConfigId;

    @ExcelProperty("设备id")
    private String deviceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
