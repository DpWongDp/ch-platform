package com.sn.platform.module.assets.controller.admin.processtype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 生产工艺类型宏观 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProcessTypeBaseVO {

    @Schema(description = "宏观工艺名称", example = "芋艿")
    private String processName;

    @Schema(description = "工艺编码", example = "你猜")
    private String processCode;

    @Schema(description = "微观工艺id(逗号分隔)", example = "芋艿")
    private String processDetailIds;

}
