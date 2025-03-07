package com.sn.platform.module.assets.controller.admin.product.vo.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 产品信息 Excel 导出 Request VO，参数和 ProductPageReqVO 是一致的")
@Data
public class ProductExportReqVO {

    @Schema(description = "产品编码")
    private String productCode;

    @Schema(description = "产品名称", example = "芋艿")
    private String productName;

    @Schema(description = "设备类型", example = "2")
    private String deviceType;

    @Schema(description = "物模型")
    private String metadata;

    @Schema(description = "所属品类ID", example = "30860")
    private String classifiedId;

    @Schema(description = "所属品类编码多个支持','隔开", example = "30860")
    private String categoryCode;

    @Schema(description = "所属品类名称", example = "李四")
    private String classifiedName;

    @Schema(description = "图片地址", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "状态(0:禁用,1:启用)")
    private Boolean state;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "产品编码多个")
    private List<String> productCodes;

}
