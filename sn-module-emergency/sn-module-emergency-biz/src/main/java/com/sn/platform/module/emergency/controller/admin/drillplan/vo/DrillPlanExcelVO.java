package com.sn.platform.module.emergency.controller.admin.drillplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 应急演练计划管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class DrillPlanExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("应急演练计划名称")
    private String emergencyDrilName;

    @ExcelProperty("演练日期")
    private LocalDateTime emergencyDrilTime;

    @ExcelProperty("应急预案类型(emergency_proposal_type) 0 综合应急预案 1 专项应急预案 2 现场处置预案")
    private int emergencyProposalType;

    @ExcelProperty("发布状态(emergency_drill_state)0 停止,1 发布")
    private int status;

    @ExcelProperty("负责部门id")
    private Long departmentId;

    @ExcelProperty("负责人id")
    private Long majorPeopleId;

    @ExcelProperty("演练项目")
    private String emergencyDrilProject;

    @ExcelProperty("演练方式")
    private String emergencyDrilWay;

    @ExcelProperty("应急预案id")
    private Long emergencyProposalId;

    @ExcelProperty("备注")
    private String remark;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("演练级别(emergency_dril_type) 0 公司级,1 部门级,2 车间级")
    private int emergencyDrilType;

    @ExcelProperty("演练频率(emergency_drill_frequency_type) 0 每年,1 每月,2 临时")
    private int emergencyDrilFrequencyType;

    @ExcelProperty("演练频率cron表达式")
    private String emergencyDrilCron;

}
