package com.sn.platform.module.assets.controller.admin.product.vo.category;

import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 产品分类信息 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductCategoryDeviceRespVO extends ProductCategoryBaseVO {
    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "13652")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
    @Schema(description = "设备列表")
    private List<ProductRespVO> deviceDOList;
}
