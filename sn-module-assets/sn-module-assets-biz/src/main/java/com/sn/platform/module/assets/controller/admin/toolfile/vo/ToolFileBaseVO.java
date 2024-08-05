package com.sn.platform.module.assets.controller.admin.toolfile.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 计量工具设备资料 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class ToolFileBaseVO {

    @Schema(description = "计量工具id", example = "27097")
    private Long meteringToolId;

    @Schema(description = "文件名称", example = "李四")
    private String fileName;

    @Schema(description = "文件id", example = "24452")
    private Long fileId;

}
