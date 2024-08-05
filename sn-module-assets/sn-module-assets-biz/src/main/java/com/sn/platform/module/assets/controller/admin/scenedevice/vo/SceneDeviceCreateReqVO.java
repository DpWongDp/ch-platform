package com.sn.platform.module.assets.controller.admin.scenedevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 生产设备场景关联设备管理创建 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SceneDeviceCreateReqVO extends SceneDeviceBaseVO {

}
