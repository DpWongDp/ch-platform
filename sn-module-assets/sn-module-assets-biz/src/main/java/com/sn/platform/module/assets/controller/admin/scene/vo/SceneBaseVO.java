package com.sn.platform.module.assets.controller.admin.scene.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 生产设备场景管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SceneBaseVO {

    @Schema(description = "生产设备场景名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotNull(message = "生产设备场景名字不能为空")
    private String assetsSceneName;

    @Schema(description = "状态 0 未启用,1 启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "状态 0 未启用,1 启用不能为空")
    private Integer status;

    @Schema(description = "备注", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "备注不能为空")
    private String remarks;

}
