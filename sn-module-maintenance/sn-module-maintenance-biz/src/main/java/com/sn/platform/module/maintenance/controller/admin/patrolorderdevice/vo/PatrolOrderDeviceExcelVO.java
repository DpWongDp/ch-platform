package com.sn.platform.module.maintenance.controller.admin.patrolorderdevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 巡检工单关联设备管理 Excel VO
 *
 * @author 广西文船
 */
@Data
public class PatrolOrderDeviceExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("订单id")
    private Long orderId;

    @ExcelProperty("设备id")
    private Long deviceId;

    @ExcelProperty("系统参数CommonOrderDeviceStatus")
    private Integer status;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
