package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class LocationDeviceCreateReqVO {
    
    @Schema(description = "区域ID", example = "28712")
    private String locationId;
    
    @Schema(description = "设备类型(1水表,2电表)", example = "1")
    private Integer type;
    
    @Schema(description = "设备列表")
    private List<LocationDeviceRelationCreateReqVO> list;
}
