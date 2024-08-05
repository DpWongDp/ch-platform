package com.sn.platform.module.energy.controller.admin.devicedrawing.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 能源设备图纸关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceDrawingCreateReqVO extends DeviceDrawingBaseVO {

}
