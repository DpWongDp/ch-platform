package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 设备用能配置和设备关联 Excel VO
 *
 * @author 生产安全
 */
@Data
public class ProductDeviceRelationExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("产品id或者设备id")
    private Long productId;

    @ExcelProperty("设备ID(电表)")
    private Long deviceId;

    @ExcelProperty("(区分产品或设备)1.产品,2.设备")
    private Integer type;

    @ExcelProperty("产品/设备名称")
    private String productName;
    
    @ExcelProperty("绑定设备名称")
    private String deviceName;
}
