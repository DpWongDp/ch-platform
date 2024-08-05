package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 区域用能配置和设备关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class LocationDeviceRelationCreateReqVO extends LocationDeviceRelationBaseVO {

}
