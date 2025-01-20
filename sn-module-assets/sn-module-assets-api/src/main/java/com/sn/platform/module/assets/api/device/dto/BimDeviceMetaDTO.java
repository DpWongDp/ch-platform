package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BimDeviceMetaDTO {

    @Schema(description = "设备编号")
    private String deviceCode;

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
