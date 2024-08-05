package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 设备用能配置和设备关联 Excel 导出 Request VO，参数和 ProductDeviceRelationPageReqVO 是一致的")
@Data
public class ProductDeviceRelationExportReqVO {
    @Schema(description = "产品id或者设备id", example = "14921")
    private Long id;
    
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
