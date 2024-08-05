package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 设备用能配置和设备关联创建 Request VO")
@Data
@ToString(callSuper = true)
public class ProductDeviceCreateReqVO {
    @Schema(description = "(区分产品或设备)1.产品,2.设备", example = "2")
    private Integer type;
    
    @Schema(description = "产品id或者设备id", example = "14921")
    private Long productId;
    
    @Schema(description = "关联列表")
    private List<ProductDeviceRelationCreateReqVO> list;
    
    
}
