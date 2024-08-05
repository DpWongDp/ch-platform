package com.sn.platform.module.rules.controller.admin.devicerule.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备规则 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class DeviceRuleExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("告警编码")
    private String code;

    @ExcelProperty("规则名称")
    private String name;
    
    @ExcelProperty("设备ID")
    private Long deviceId;
    
    @ExcelProperty("设备编码")
    private String deviceCode;
    
    @ExcelProperty("关联设备名称")
    private String deviceName;

    @ExcelProperty("状态")
    private Byte enabled;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
