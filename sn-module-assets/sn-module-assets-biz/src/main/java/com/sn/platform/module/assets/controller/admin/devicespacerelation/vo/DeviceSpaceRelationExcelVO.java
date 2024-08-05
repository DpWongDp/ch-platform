package com.sn.platform.module.assets.controller.admin.devicespacerelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 设备空间关系 Excel VO
 *
 * @author ZHH
 */
@Data
public class DeviceSpaceRelationExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("设备ID")
    private String deviceId;

    @ExcelProperty("位置ID")
    private String spaceId;

}
