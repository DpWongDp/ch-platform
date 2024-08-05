package com.sn.platform.module.rules.controller.admin.technique.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产工艺 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class TechniqueExcelVO {

    @ExcelProperty("主键ID")
    private String id;

    @ExcelProperty("工程编号")
    private String code;

    @ExcelProperty("工程名称")
    private String name;

    @ExcelProperty("工程种类")
    private String projectCategoryCode;

    @ExcelProperty("经营订单编号")
    private String orderCode;

    @ExcelProperty("经营订单名称")
    private String orderName;

    @ExcelProperty("计划编号")
    private String planDetailCode;

    @ExcelProperty("计划名称")
    private String planDetailName;

    @ExcelProperty("计划审核状态")
    private String approvalStatus;

    @ExcelProperty("计划执行状态")
    private String planDetailStatus;

    @ExcelProperty("机位号")
    private String seatCode;

    @ExcelProperty("管段号")
    private String pipeCode;

    @ExcelProperty("管节号")
    private String pipeJointCode;

    @ExcelProperty("关联工序")
    private String projectTechnology;

    @ExcelProperty("关联设备名称（多个）")
    private String correlationDeviceName;

    @ExcelProperty("计划开始日期")
    private LocalDateTime startTime;

    @ExcelProperty("计划完成日期")
    private LocalDateTime endTime;

    @ExcelProperty("实际开始日期")
    private LocalDateTime respStartTime;

    @ExcelProperty("实际完成日期")
    private LocalDateTime respEndTime;

    @ExcelProperty("周期（天）")
    private Integer cycle;

    @ExcelProperty("责任人")
    private String respUserName;

    @ExcelProperty("责任部门")
    private String responsibleDept;

    @ExcelProperty("主物量名称")
    private String mainVolumeFlag;

    @ExcelProperty("关联设备id（多个）")
    private String correlationDeviceId;

}
