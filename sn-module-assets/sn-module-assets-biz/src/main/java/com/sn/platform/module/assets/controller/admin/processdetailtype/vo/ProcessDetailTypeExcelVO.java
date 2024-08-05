package com.sn.platform.module.assets.controller.admin.processdetailtype.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产工艺详细工艺 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class ProcessDetailTypeExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("工艺类型名称")
    private String processDeName;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
