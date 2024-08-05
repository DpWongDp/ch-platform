package com.sn.platform.module.maintenance.controller.admin.patrolplandevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 巡检关联设备 Excel VO
 *
 * @author 广西文船
 */
@Data
public class PatrolPlanDeviceExcelVO {

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("巡检计划id")
    private String maintenancePlanId;

    @ExcelProperty("设备id")
    private String deviceId;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
