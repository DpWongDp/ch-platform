package com.sn.platform.module.assets.controller.admin.scene.vo;

import com.sn.platform.module.assets.dal.dataobject.scenedevice.SceneDeviceDO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Schema(description = "管理后台 - 生产设备场景管理创建 Request VO")
@Data
@ToString(callSuper = true)
public class CreateSceneDeviceReqVO {
    @Schema(description = "生产设备场景id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "生产设备场景id不能为空")
    private Long sceneId;
    @Schema(description = "生产设备场景关联设备id", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<SceneDeviceDO> list;
}
