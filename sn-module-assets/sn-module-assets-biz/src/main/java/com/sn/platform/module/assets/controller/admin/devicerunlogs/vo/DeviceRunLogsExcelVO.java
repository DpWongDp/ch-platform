package com.sn.platform.module.assets.controller.admin.devicerunlogs.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备运行时长日志记录 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class DeviceRunLogsExcelVO {
    @ExcelProperty("启动时间")
    private LocalDateTime collectionTime;

    @ExcelProperty("停止时间")
    private LocalDateTime lastCollectionTime;

    @ExcelProperty("运行时长（分钟）")
    private String runTime;

}
