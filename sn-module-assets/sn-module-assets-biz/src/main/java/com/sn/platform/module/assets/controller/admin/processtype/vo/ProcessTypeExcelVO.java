package com.sn.platform.module.assets.controller.admin.processtype.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 生产工艺类型宏观 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class ProcessTypeExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("工艺名称")
    private String processName;

    @ExcelProperty("描述")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
