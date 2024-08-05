package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备用能配置和设备关联分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductDeviceRelationPageReqVO extends PageParam {

    @Schema(description = "产品id或者设备id", example = "14921")
    private Long productId;
    /**
     * 产品/设备名称
     */
    @Schema(description = "产品/设备名称")
    private String productName;

    @Schema(description = "设备ID(电表)", example = "30671")
    private Long deviceId;
    /**
     * 绑定设备名称
     */
    @Schema(description = "绑定设备名称")
    private String deviceName;
    
    @Schema(description = "(区分产品或设备)1.产品,2.设备", example = "2")
    private Integer type;
    
    @Schema(description = "产品编号", example = "14921")
    private String productDeviceCode;
    
    @Schema(description = "设备编号", example = "14921")
    private String deviceCode;
    
    @Schema(description = "产品名字", example = "14921")
    private String productOrDeviceName;

}
