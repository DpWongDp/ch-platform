package com.sn.platform.module.maintenance.controller.admin.templateorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 工单记录管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TemplateOrderExcelVO {

    @ExcelProperty("工单编号")
    private String orderCode;

    @ExcelProperty("名称")
    private String name;

    @ExcelProperty("开始执行时间")
    private Date completeStartTime;


    @ExcelProperty("执行结束时间")
    private Date completeEndTime;

    @ExcelProperty("工单执行人")
    private String userName;
    /**
     * 状态 系统参数maintenanceOrderStatus 中文名
     */
    @ExcelProperty("状态")
    private String statusName;


}
