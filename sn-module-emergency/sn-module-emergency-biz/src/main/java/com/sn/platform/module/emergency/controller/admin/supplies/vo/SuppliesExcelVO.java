package com.sn.platform.module.emergency.controller.admin.supplies.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 应急物资 Excel VO
 *
 * @author 广西文船
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ColumnWidth(18)
public class SuppliesExcelVO {

    @ExcelProperty("应急预案编号")
    private String emergencyProposalId;
    @ExcelProperty("应急预案名称")
    private String emergencyProposalName;
    @ExcelProperty("物资名字")
    private String materialsName;
    @ExcelProperty("物资类型")
    private String materialsTypeName;
    @ExcelProperty("规格类型")
    private String specificationsType;

    @ExcelProperty("物资数量")
    private Long materialsNum;

    @ExcelProperty("存放位置")
    private String location;

    @ExcelProperty("主负责人")
    private String majorPeopleName;
    /**
     * 主负责人电话
     */
    @ExcelProperty("主负责人电话")
    private String majorPeopleTel;

}
