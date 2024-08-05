package com.sn.platform.module.assets.controller.admin.scenedevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 生产设备场景关联设备管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SceneDeviceBaseVO {

    @Schema(description = "生产设备场景id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18713")
    @NotNull(message = "生产设备场景id不能为空")
    private Long assetsSceneId;

    @Schema(description = "设备id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1049")
    @NotNull(message = "设备id不能为空")
    private Long deviceId;

}
