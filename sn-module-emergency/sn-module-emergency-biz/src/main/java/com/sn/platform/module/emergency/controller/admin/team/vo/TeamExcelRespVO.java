package com.sn.platform.module.emergency.controller.admin.team.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 应急队伍 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TeamExcelRespVO {

    @ExcelProperty("应急预案编号")
    private String emergencyProposalId;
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


}
