package com.sn.platform.module.risk.controller.admin.check.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 风险-检查类型 Excel VO
 *
 * @author 广西文船
 */
@Data
public class CheckTypeExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("检查类型编码")
    private String code;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("签到(1需要, 0不需要)")
    private Boolean sign;

    @ExcelProperty("描述(200字)")
    private String description;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
