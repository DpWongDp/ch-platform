package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 区域用能配置和设备关联 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LocationDeviceRelationRespVO extends LocationDeviceRelationBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "4401")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;


}
