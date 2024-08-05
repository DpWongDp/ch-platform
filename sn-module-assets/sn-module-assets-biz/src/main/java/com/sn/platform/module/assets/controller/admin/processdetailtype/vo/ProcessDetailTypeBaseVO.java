package com.sn.platform.module.assets.controller.admin.processdetailtype.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 生产工艺详细工艺 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ProcessDetailTypeBaseVO {

    @Schema(description = "工艺类型名称", example = "芋艿")
    private String processDeName;

    @Schema(description = "工艺编码", example = "你说的对")
    private String processDeCode;

}
