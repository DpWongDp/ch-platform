package com.sn.platform.module.assets.controller.admin.deviceruntime.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备运行时长记录 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class DeviceRunTimeExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("类型,online在线 offline离线 running运行 fault故障")
    private String type;

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("设备code")
    private String deviceCode;

    @ExcelProperty("运行状态,0未启动 1运行中")
    private Integer runState;

    @ExcelProperty("年")
    private Integer year;

    @ExcelProperty("月")
    private Integer month;

    @ExcelProperty("日")
    private Integer day;

    @ExcelProperty("小时")
    private Integer hour;

    @ExcelProperty("分")
    private Integer minute;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
