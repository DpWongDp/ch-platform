package com.sn.platform.module.assets.controller.admin.toolfile.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 计量工具设备资料 Excel 导出 Request VO，参数和 ToolFilePageReqVO 是一致的")
@Data
public class ToolFileExportReqVO {

    @Schema(description = "计量工具id", example = "27097")
    private Long meteringToolId;

    @Schema(description = "文件名称", example = "李四")
    private String fileName;

    @Schema(description = "文件id", example = "24452")
    private Long fileId;

}
