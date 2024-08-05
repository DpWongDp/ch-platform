package com.sn.platform.module.rules.controller.admin.ruleconfig.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 告警规则配置 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class RuleConfigExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("告警规则编号")
    private String configCode;

    @ExcelProperty("工程编号")
    private String code;

    @ExcelProperty("工程名称")
    private String name;

    @ExcelProperty("工程种类")
    private String projectCategoryCode;

    @ExcelProperty("计划编号")
    private String planDetailCode;

    @ExcelProperty("计划名称")
    private String planDetailName;

    @ExcelProperty("关联工序")
    private String projectTechnology;

    @ExcelProperty("关联设备id（单个）")
    private String correlationDeviceId;

    @ExcelProperty("关联设备名称")
    private String correlationDeviceName;

    @ExcelProperty("计划开始日期")
    private LocalDateTime startTime;

    @ExcelProperty("计划完成日期")
    private LocalDateTime endTime;

    @ExcelProperty("实际开始日期")
    private LocalDateTime respStartTime;

    @ExcelProperty("实际完成日期")
    private LocalDateTime respEndTime;

    @ExcelProperty("启用状态(0禁用,1启用,默认0)")
    private Integer enabled;

}
