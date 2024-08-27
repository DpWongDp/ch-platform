package com.sn.platform.module.infra.controller.admin.fileslice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * 分片文件 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class FileSliceBaseVO {

    @Schema(description = "配置编号", example = "5427")
    private Long configId;

    @Schema(description = "父文件key")
    private String parentKey;

    @Schema(description = "文件路径", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "文件路径不能为空")
    private String path;

    @Schema(description = "文件 URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotNull(message = "文件 URL不能为空")
    private String url;

    @Schema(description = "文件类型", example = "1")
    private String type;

    @Schema(description = "文件大小")
    private Integer size;

    @Schema(description = "分片文件页数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "分片文件页数不能为空")
    private Integer pageNum;

}
