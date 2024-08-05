package com.sn.platform.module.assets.controller.admin.quantitytype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 物量类型宏观 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class QuantityTypeBaseVO {

    @Schema(description = "物量编码")
    private String volume;

    @Schema(description = "物量单位")
    private String volumeUnit;

    @Schema(description = "物量类型", example = "2")
    private String volumeType;

}
