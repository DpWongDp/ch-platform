package com.sn.platform.module.security.controller.admin.deploydevicerelation.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人员与人脸组关系 Excel VO
 *
 * @author ZhangHH
 */
@Data
public class DeployDeviceRelationExcelVO {

    @ExcelProperty("人脸组布控ID")
    private String deployId;

    @ExcelProperty("设备编码")
    private String deviceCode;

    @ExcelProperty("第三方标识符")
    private String cameraIndexCodes;

    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
