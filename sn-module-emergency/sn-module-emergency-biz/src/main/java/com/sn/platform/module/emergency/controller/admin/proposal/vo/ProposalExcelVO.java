package com.sn.platform.module.emergency.controller.admin.proposal.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

/**
 * 应急预案管理 Excel VO
 *
 * @author 广西文船
 */
@Data
@ColumnWidth(14)
public class ProposalExcelVO {
    @ExcelProperty("应急预案编号")
    private String emergencyProposalCode;

    @ExcelProperty("应急预案名称")
    private String emergencyProposalName;
    @ExcelProperty("应急预案类型")
    private String emergencyProposalTypeName;
    @ExcelProperty("事故类型")
    private String accidentTypeName;
    @ExcelProperty("是否已备案")
    private String statusName;
    @ExcelProperty("指挥长名字")
    private String majorPeopleName;
    @ExcelProperty("指挥长电话")
    private String majorPeopleTel;

    @ExcelProperty("副指挥长")
    @ColumnWidth(35)
    private String deputPeopleExcelList;
    @ExcelProperty("其他队员")
    @ColumnWidth(35)
    private String orderPeopleExcelList;
    @ExcelProperty("参加单位")
    @ColumnWidth(35)
    private String joinUnitExcelList;
    @ExcelProperty("采取措施")
    private String measures;
}
