package com.sn.platform.module.assets.controller.admin.toolfile.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 计量工具设备资料 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ToolFileRespVO extends ToolFileBaseVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "3327")
    private Long id;

    @Schema(description = "上传时间")
    private LocalDateTime uploadTime;

    @Schema(description = "上传者")
    private String uploader;

    @Schema(description = "文件大小")
    private Integer size;
}
