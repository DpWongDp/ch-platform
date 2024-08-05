package com.sn.platform.module.risk.controller.admin.inspectplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 安全检查计划 Excel VO
 *
 * @author 广西文船
 */
@Data
public class InspectPlanExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("检查计划名称")
    private String name;

    @ExcelProperty("流程实例的编号")
    private String processInstanceId;

    @ExcelProperty("检查类型ID(risk_check_type.id)")
    private Long checkTypeId;

    @ExcelProperty("检查类型名称(risk_check_type.name)")
    private String checkTypeName;

    @ExcelProperty("发起人ID")
    private Long initiatorId;

    @ExcelProperty("发起人姓名")
    private String initiatorName;

    @ExcelProperty("发起人部门ID")
    private Long initiatorDeptId;

    @ExcelProperty("发起人部门名称")
    private String initiatorDeptName;

    @ExcelProperty("组长ID")
    private Long leaderId;

    @ExcelProperty("组长姓名")
    private String leaderName;

    @ExcelProperty("检察人员ID")
    private String inspectorId;

    @ExcelProperty("检察人员姓名")
    private String inspectorName;

    @ExcelProperty("循环周期")
    private Integer periodType;

    @ExcelProperty("循环日期")
    private Integer periodDate;

    @ExcelProperty("corn表达式")
    private String corn;
    
    @ExcelProperty("检查频率")
    private String inspectRate;

    @ExcelProperty("被检部门ID")
    private Long inspectDeptId;

    @ExcelProperty("被检部门名称")
    private String inspectDeptName;

    @ExcelProperty("集合地点")
    private String assemblingPlace;

    @ExcelProperty("计划状态")
    private Byte enabled;

    @ExcelProperty("描述(200字)")
    private String describe;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
