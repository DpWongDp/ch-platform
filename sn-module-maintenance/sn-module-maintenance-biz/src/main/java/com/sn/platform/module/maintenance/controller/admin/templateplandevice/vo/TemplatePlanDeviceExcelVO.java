package com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 保养计划关联设备 Excel VO
 *
 * @author 广西文船
 */
@Data
public class TemplatePlanDeviceExcelVO {

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("id")
    private Long id;

    @ExcelProperty("保养计划id")
    private Long maintenancePlanId;

    @ExcelProperty("设备id")
    private Long deviceId;

}
