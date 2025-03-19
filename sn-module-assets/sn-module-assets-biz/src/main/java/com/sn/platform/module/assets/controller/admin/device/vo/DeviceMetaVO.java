package com.sn.platform.module.assets.controller.admin.device.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备物模型数据VO类
 * @author wangyusi
 */
@Data
public class DeviceMetaVO {

    @Schema(description = "设备id")
    private String deviceId;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "设备三方ID")
    private String thirdId;

    @Schema(description = "物模型属性标识符('IA','WP','online‘等)")
    private String property;

    @Schema(description = "物模型参数值")
    private String value;

    @Schema(description = "物模型参数描述")
    private String strValue;

    @Schema(description = "时间戳")
    private Long timestamp;

    @Schema(description = "属性名称")
    private String propertyName;

    @Schema(description = "单位")
    private String unit;

}
