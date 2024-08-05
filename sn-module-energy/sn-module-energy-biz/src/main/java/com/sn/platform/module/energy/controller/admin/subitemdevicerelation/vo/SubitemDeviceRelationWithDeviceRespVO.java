package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <h1>分项用能配置 RespVO</h1>
 * @author laona
 * @since 2024-06-03
 */
@Schema(description = "管理后台 - 分项用能配置 Response VO")
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class SubitemDeviceRelationWithDeviceRespVO implements Serializable {
    
    @Schema(description = "主键ID")
    private Long id;
    
    @Schema(description = "分项ID")
    private Long subitemId;
    
    @Schema(description = "分项名称")
    private String subitemName;
    /**
     * 设备数量
     */
    @Schema(description = "设备数量")
    private Long deviceNum;
    
}
