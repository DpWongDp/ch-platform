package com.sn.platform.module.assets.controller.admin.pendingdevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 运行时长待定设备创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PendingDeviceCreateReqVO extends PendingDeviceBaseVO {

}
