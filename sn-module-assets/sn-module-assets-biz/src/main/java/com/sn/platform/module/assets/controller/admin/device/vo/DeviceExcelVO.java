package com.sn.platform.module.assets.controller.admin.device.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.sn.platform.framework.excel.core.annotations.DictFormat;
import com.sn.platform.framework.excel.core.convert.DictConvert;
import com.sn.platform.module.assets.enums.DictTypeConstants;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 设备信息 Excel VO
 *
 * @author lidongming
 */
@Data
public class DeviceExcelVO {

    @ExcelProperty("主键")
    private Long id;

    @ExcelProperty("设备名称")
    private String deviceName;

    @ExcelProperty("设备编码")
    private String deviceCode;

    @ExcelProperty("第三方标识")
    private String thirdId;

    @ExcelProperty(value ="设备类型(device:直连设备,gateway:网关设备,childrenDevice:网关子设备)", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.DEVICE_TYPE)
    private String deviceType;

    @ExcelProperty("派生(独立)物模型")
    private String deriveMetadata;

    @ExcelProperty("产品id")
    private String productId;

    @ExcelProperty("产品名称")
    private String productName;

    @ExcelProperty("安装位置")
    private String spaceName;

    @ExcelProperty(value = "状态(notActive:禁用,online:在线,offline:离线,fault:故障)", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.DEVICE_STATE)
    private String state;

    @ExcelProperty("二维码地址")
    private String qrcodeUrl;

    @ExcelProperty("品牌")
    private String brands;

    @ExcelProperty("型号")
    private String model;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty(value = "出厂日期")
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDateTime productionDate;

    @ExcelProperty(value = "安装日期")
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDateTime installationDate;

}
