package com.sn.platform.module.assets.controller.admin.devicemodelhis.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备历史数据关联创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceModelHisCreateReqVO extends DeviceModelHisBaseVO {

}
