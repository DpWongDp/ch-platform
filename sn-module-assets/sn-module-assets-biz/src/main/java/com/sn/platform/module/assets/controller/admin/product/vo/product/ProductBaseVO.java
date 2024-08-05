package com.sn.platform.module.assets.controller.admin.product.vo.product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 产品信息 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProductBaseVO {

    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "产品编码不能为空")
    private String productCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotNull(message = "产品名称不能为空")
    private String productName;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "设备类型不能为空")
    private String deviceType;

    @Schema(description = "物模型")
    private String metadata;

    @Schema(description = "所属品类ID", example = "30860")
    private String classifiedId;

    @Schema(description = "所属品类名称", example = "李四")
    private String classifiedName;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "状态(0:禁用,1:启用)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "状态(0:禁用,1:启用)不能为空")
    private Boolean state;

    @Schema(description = "网关子设备父产品id", example = "1")
    private Long parentId;

}
