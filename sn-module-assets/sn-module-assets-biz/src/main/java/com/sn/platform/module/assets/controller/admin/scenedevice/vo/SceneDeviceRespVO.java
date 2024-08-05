package com.sn.platform.module.assets.controller.admin.scenedevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 生产设备场景关联设备管理 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SceneDeviceRespVO extends SceneDeviceBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "29427")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
