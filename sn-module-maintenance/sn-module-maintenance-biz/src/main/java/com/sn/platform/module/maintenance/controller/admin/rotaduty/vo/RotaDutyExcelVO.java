package com.sn.platform.module.maintenance.controller.admin.rotaduty.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 值班管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class RotaDutyExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("值班人员id")
    private Long dutyUser;

    @ExcelProperty("值班类型id")
    private String typeId;

    @ExcelProperty("创建时间")
    private Date dutyTime;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
