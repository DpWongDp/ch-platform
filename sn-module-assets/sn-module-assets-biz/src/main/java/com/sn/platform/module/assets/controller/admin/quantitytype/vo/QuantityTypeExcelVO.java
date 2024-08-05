package com.sn.platform.module.assets.controller.admin.quantitytype.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 物量类型宏观 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class QuantityTypeExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("物量编码")
    private String volume;

    @ExcelProperty("物量单位")
    private String volumeUnit;

    @ExcelProperty("物量类型")
    private String volumeType;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
