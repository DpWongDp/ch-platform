package com.sn.platform.module.assets.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品分类信息 Excel 导出 Request VO，参数和 ProductCategoryPageReqVO 是一致的")
@Data
public class ProductCategoryExportReqVO {

    @Schema(description = "类别编码")
    private String categoryCode;

    @Schema(description = "类别名称", example = "李四")
    private String categoryName;

    @Schema(description = "父id", example = "17089")
    private Long parentId;

    @Schema(description = "排序序号")
    private Long sortIndex;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
