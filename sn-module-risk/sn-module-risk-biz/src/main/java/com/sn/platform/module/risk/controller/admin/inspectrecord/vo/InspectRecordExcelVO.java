package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 安全检查记录 Excel VO
 *
 * @author 广西文船
 */
@Data
public class InspectRecordExcelVO {
    
    @ExcelProperty("主键ID")
    private Long id;
    
    @ExcelProperty("检查计划ID")
    private Long planId;
    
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
    
    @ExcelProperty("检查人员ID")
    private String inspectorId;
    
    @ExcelProperty("检查人员姓名")
    private String inspectorName;
    
    @ExcelProperty("集合地点")
    private String assemblingPlace;
    
    @ExcelProperty("检查状态(0未检查,1已检查)")
    private Byte inspectState;
    
    @ExcelProperty("检查结果")
    private String result;
    
    @ExcelProperty("验收负责人ID")
    private Long acceptorId;
    
    @ExcelProperty("验收负责人姓名")
    private String acceptorName;
    
    @ExcelProperty("签发负责人ID")
    private Long assessmentId;
    
    @ExcelProperty("签发负责人姓名")
    private String assessmentName;
    
    @ExcelProperty("签发人签名图片")
    private String assessmentPic;
    
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    @ExcelProperty("整改结果")
    private String reformResult;
    
    @ExcelProperty("验收结果")
    private String acceptorResult;
    
    @ExcelProperty("复查整改结果")
    private String reviewReformResult;
    
    @ExcelProperty("复查验收负责人ID")
    private Long reviewAcceptorId;
    
    @ExcelProperty("复查验收负责人姓名")
    private String reviewAcceptorName;
    
    @ExcelProperty("复查验收结果")
    private String reviewAcceptorResult;
    
    @ExcelProperty("检查日期")
    private Date inspectDate;
    
    @ExcelProperty("流程状态")
    private Integer state;
    /**
     * 备注描述
     */
    @ExcelProperty("备注描述")
    private String description;
    /**
     * 责任整改期限
     */
    @ExcelProperty("责任整改期限")
    private Date reformDate;
    
    /**
     * 被检部门ID
     */
    @ExcelProperty("被检部门ID")
    private Long inspectDeptId;
    /**
     * 被检部门名称
     */
    @ExcelProperty("被检部门名称")
    private String inspectDeptName;
}
