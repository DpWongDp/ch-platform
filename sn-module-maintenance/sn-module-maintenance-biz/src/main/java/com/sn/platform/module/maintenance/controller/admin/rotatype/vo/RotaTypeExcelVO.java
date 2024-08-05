package com.sn.platform.module.maintenance.controller.admin.rotatype.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.sql.Time;
import java.time.LocalDateTime;

/**
 * 班次类型管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class RotaTypeExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("班次名字")
    private String name;

    @ExcelProperty("开始时间")
    private Time startTime;

    @ExcelProperty("结束时间")
    private Time endTime;

    @ExcelProperty("是否启用(0:不启用,1:启用)")
    private Byte isEnable;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
