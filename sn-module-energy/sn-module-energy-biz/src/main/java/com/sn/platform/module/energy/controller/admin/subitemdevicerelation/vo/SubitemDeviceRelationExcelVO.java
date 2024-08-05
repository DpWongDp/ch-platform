package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 分项用能配置 Excel VO
 *
 * @author 超级管理员
 */
@Data
public class SubitemDeviceRelationExcelVO {

    @ExcelProperty("主键ID")
    private Long id;

    @ExcelProperty("分项ID")
    private Long subitemId;

    @ExcelProperty("设备名称")
    private Long deviceId;

    @ExcelProperty("类型(1电表,2水表,3气表)")
    private Integer type;

}
