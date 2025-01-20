package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 批量创建 ReqVO
 */
@Schema(description = "管理后台 - 分项用能配置创建 Request VO")
@Data
public class SubitemDeviceRelationCreateBatchReqVO implements Serializable {
    
    @Schema(description = "分项ID")
    @NotNull(message = "分项ID[subitemId]不能为空")
    private Long subitemId;
    
    @Schema(description = "设备列表")
    private List<SubitemDeviceRelationBaseVO> deviceList;
    
    @Schema(description = "类型(1电表,2水表,3气表)")
    @NotNull(message = "类型[type]不能为空")
    private Integer type;
    
}
