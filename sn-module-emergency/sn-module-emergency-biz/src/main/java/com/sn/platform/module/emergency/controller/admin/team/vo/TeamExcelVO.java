package com.sn.platform.module.emergency.controller.admin.team.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 应急队伍 Excel VO
 *
 * @author 广西文船
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ColumnWidth(18)
public class TeamExcelVO {

    @ExcelProperty("应急预案编号")
    private String emergencyProposalId;
    @ExcelProperty("应急预案名称")
    private String emergencyProposalName;
    @ExcelProperty("队伍类型")
    private String teamTypeName;

    @ExcelProperty("队伍名称")
    private String teamName;
    @ExcelProperty("负责人")
    private String majorPeopleName;
    @ExcelProperty("负责人电话")
    private String majorPeopleTel;
    @ExcelProperty("分管负责人")
    private String deputyPeopleName;
    @ExcelProperty("分管负责人电话")
    private String deputyPeopleTel;
    @ColumnWidth(40)
    @ExcelProperty("队伍成员")
    private String teamPropleExcelList;

}
