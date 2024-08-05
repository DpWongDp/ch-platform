package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备用能配置和设备关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProductDeviceRelationBaseVO {

    @Schema(description = "产品id或者设备id", example = "14921")
    private Long productId;

    @Schema(description = "设备ID(电表)", example = "30671")
    private Long deviceId;

    @Schema(description = "(区分产品或设备)1.产品,2.设备", example = "2")
    private Integer type;
    /**
     * 产品/设备名称
     */
    @Schema(description = "产品/设备名称")
    private String productName;
    /**
     * 绑定设备名称
     */
    @Schema(description = "绑定设备名称")
    private String deviceName;
}
