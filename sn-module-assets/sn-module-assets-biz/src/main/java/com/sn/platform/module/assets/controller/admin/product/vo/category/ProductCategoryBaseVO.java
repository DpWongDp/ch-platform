package com.sn.platform.module.assets.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 产品分类信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProductCategoryBaseVO {

    @Schema(description = "类别编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "类别编码不能为空")
    private String categoryCode;

    @Schema(description = "类别名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotNull(message = "类别名称不能为空")
    private String categoryName;

    @Schema(description = "父id", requiredMode = Schema.RequiredMode.REQUIRED, example = "17089")
    @NotNull(message = "父id不能为空")
    private String parentId;

    @Schema(description = "排序序号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "排序序号不能为空")
    private Long sortIndex;

    @Schema(description = "类别名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String label;

}
