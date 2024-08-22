package com.sn.platform.module.infra.controller.admin.fileslice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;


@Schema(description = "管理后台 - 分片文件 Response VO")
@Data
@ToString(callSuper = true)
public class FileSliceRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5282")
    private Long id;

    @Schema(description = "源文件名称，包含文件后缀")
    @NotNull(message = "源文件名称不能为空")
    private String fileName;

    @Schema(description = "当前分片页")
    private Integer chunkNumber;

    @Schema(description = "总分片页")
    private Integer totalChunks;

    @Schema(description = "源文件总大小")
    private Integer totalChunkSize;

    @Schema(description = "分片文件总大小")
    private Integer chunkSize;

    @Schema(description = "源文件MD5")
    @NotNull(message = "源文件MD5不能为空")
    private String fileSign;

    @Schema(description = "分片文件MD5")
    private String chunkFileSign;

    @Schema(description = "分片文件二进制流")
    private MultipartFile file;

}
