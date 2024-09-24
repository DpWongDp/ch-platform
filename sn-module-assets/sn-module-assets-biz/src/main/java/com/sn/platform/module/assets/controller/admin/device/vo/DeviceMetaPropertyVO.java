package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.module.security.enums.security.DealTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备物模型数据VO类
 * @date 2024/9/24
 */
@Data
public class DeviceMetaPropertyVO {

    @Schema(description = "物模型属性标识符('IA','WP','online‘等)")
    private String propertyCode;

    @Schema(description = "物模型参数值")
    private String value;

    @Schema(description = "物模型参数描述")
    private String strValue;

    @Schema(description = "时间戳")
    private Long timestamp;

    @Schema(description = "中文属性名")
    private String propertyName;

    @Schema(description = "单位")
    private String unit;

}
