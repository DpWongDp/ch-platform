package com.sn.platform.module.assets.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 产品分类信息 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductCategoryDeviceTreeRespVO extends ProductCategoryBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "13652")
    private String id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "产品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String productCode;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    private String productName;

    @Schema(description = "设备类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String deviceType;
    @Schema(description = "设备编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String deviceCode;
    @Schema(description = "设备名字", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "设备名字不能为空")
    private String deviceName;
    @Schema(description = "物模型")
    private String metadata;

    @Schema(description = "所属品类ID", example = "30860")
    private String classifiedId;

    @Schema(description = "所属品类名称", example = "李四")
    private String classifiedName;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "空间结构树", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<ProductCategoryDeviceTreeRespVO> children;
}
