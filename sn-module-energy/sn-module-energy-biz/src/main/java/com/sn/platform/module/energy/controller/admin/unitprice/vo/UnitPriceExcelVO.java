package com.sn.platform.module.energy.controller.admin.unitprice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 能源单价配置 Excel VO
 *
 * @author 广西文船
 */
@Data
public class UnitPriceExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("能源名称")
    private String name;

    @ExcelProperty("单价")
    private String unitPrice;

    @ExcelProperty("备注")
    private String remarks;

    @ExcelProperty("能源类型")
    private int energyType;

    @ExcelProperty("单价单位")
    private String unitPriceUnit;

    @Schema(description = "巡检开始时间")
    private Date startDate;

    @Schema(description = "巡检开始时间")
    private Date endDate;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    
    @ExcelProperty("是否启用")
    private Boolean enabled;
    
    @ExcelProperty("备注(200字)")
    private String remark;
}
