package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Schema(description = "管理后台 - 区域用能配置列表 Response VO")
@Data
@ToString(callSuper = true)
public class LocationRelationRespVO {

    @Schema(description = "区域id")
    private String spaceId;
    
    @Schema(description = "区域名字")
    private String spaceName;
    
    @Schema(description = "关联的设备总数")
    private Long deviceNum;
}
