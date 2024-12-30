package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 区域用能配置和设备关联 Excel VO
 *
 * @author 广西文船
 */
@Data
public class LocationDeviceRelationExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("区域ID")
    private String locationId;

    @ExcelProperty("设备ID")
    private Long deviceId;

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("设备类型(1水表,2电表)")
    private int type;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
