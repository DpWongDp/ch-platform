package com.sn.platform.module.assets.controller.admin.deviceruntime.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备运行时长记录创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceRunTimeCreateReqVO extends DeviceRunTimeBaseVO {

}
