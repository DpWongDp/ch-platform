package com.sn.platform.module.emergency.controller.admin.proposaluser.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 应急预案关联人员 Excel VO
 *
 * @author 广西文船
 */
@Data
public class ProposalUserExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("应急预案编号")
    private Long emergencyProposalId;

    @ExcelProperty("人员编号")
    private Long userId;

    @ExcelProperty("人员电话或者")
    private String userTel;

    @ExcelProperty("参与单位名称")
    private String joinUnitName;

    @ExcelProperty("参与单位主要负责人")
    private String joinUnitUser;

    @ExcelProperty("人员类型(0=副指挥长列表,1=其他成员列表,2=参与单位列表,3=应急物资列表,4=应急队伍列表)")
    private String type;

    @ExcelProperty("参与单位主要负责人电话")
    private String joinUnitTel;

    @ExcelProperty("关联应急物资或者应急队伍的id")
    private Long relationId;

}
