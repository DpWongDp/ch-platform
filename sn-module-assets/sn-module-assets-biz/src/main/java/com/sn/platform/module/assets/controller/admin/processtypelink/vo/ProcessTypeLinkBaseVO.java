package com.sn.platform.module.assets.controller.admin.processtypelink.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 生产工艺映射 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProcessTypeLinkBaseVO {

    @Schema(description = "工艺类型id宏观", example = "28470")
    private Long processTypeId;

    @Schema(description = "工艺类型id微观", example = "22261")
    private Long processTypeDeId;

    @Schema(description = "描述", example = "你猜")
    private String description;

}
