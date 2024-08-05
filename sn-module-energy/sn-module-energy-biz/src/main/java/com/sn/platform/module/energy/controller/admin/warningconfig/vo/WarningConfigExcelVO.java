package com.sn.platform.module.energy.controller.admin.warningconfig.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用能预警配置 Excel VO
 *
 * @author 广西文船
 */
@Data
public class WarningConfigExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("策略编号")
    private String strategyCode;

    @ExcelProperty("策略名称")
    private String strategyName;

    @ExcelProperty("能源类型,1电 2水")
    private Integer energyType;

    @ExcelProperty("是否启用,0未启用 1已启用")
    private Integer enable;

    @ExcelProperty("监测类型,month:月")
    private String monitorType;
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
    @ExcelProperty("备注")
    private String remarks;
}
