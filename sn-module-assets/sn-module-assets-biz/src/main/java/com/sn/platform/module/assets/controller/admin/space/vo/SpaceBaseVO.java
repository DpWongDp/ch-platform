package com.sn.platform.module.assets.controller.admin.space.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 空间信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SpaceBaseVO {

    @Schema(description = "空间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "空间名称不能为空")
    private String spaceName;

    @Schema(description = "空间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotNull(message = "空间名称不能为空")
    private String label;

    @Schema(description = "空间编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "空间编码不能为空")
    private String spaceCode;

    @Schema(description = "父id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15594")
    @NotNull(message = "父id不能为空")
    private String parentId;

    @Schema(description = "空间面积", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "空间面积不能为空")
    private Double areaSize;

    @Schema(description = "空间类型")
    @NotNull(message = "空间类型不能为空")
    private Integer spaceType;

    @Schema(description = "空间高度", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "空间高度不能为空")
    private Double height;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "描述", example = "你猜")
    private String description;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "显示顺序", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "显示顺序不能为空")
    private Integer sort;

}
