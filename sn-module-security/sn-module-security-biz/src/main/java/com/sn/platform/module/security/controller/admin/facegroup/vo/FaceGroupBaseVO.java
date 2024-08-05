package com.sn.platform.module.security.controller.admin.facegroup.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 人脸组管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class FaceGroupBaseVO {

    @Schema(description = "名称", example = "芋艿")
    @NotNull(message = "对侧返回的人脸唯一标识")
    private String name;

    @Schema(description = "描述", example = "你说的对")
    private String description;

    @Schema(description = "对侧返回的人脸唯一标识")
    private String indexCode;

    @Schema(description = "备注")
    private String remarks;

}
