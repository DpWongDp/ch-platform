package com.sn.platform.module.security.controller.admin.defaultvideobind.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 安全管理默认摄像选择 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DefaultVideoBindBaseVO {

    @Schema(description = "工单类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "工单类型不能为空")
    private Integer orderType;

    @Schema(description = "默认显示视频设备编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26405")
    @NotNull(message = "默认显示视频设备编号不能为空")
    private String defaultShowIds;

}
