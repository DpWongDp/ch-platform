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
    private Long deviceId;

    @Schema(description = "物模型属性名('IA','WP','online‘等)")
    private String property;

    @Schema(description = "物模型参数值")
    private String value;

    @Schema(description = "物模型参数描述")
    private String strValue;

    @Schema(description = "时间戳")
    private Long timestamp;



}
