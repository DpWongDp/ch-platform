package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备历史数据关联 Excel VO
 *
 * @author 广西文船
 */
@Data
public class DeviceModelHisExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("事件id")
    private String eventId;

    @ExcelProperty("驱动唯一标识")
    private String driveIdentify;

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("设备code	")
    private String deviceCode;

    @ExcelProperty("属性名")
    private String attr;

    @ExcelProperty("属性值")
    private String value;

    @ExcelProperty("是否处理过,0否,1是")
    private String process;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
