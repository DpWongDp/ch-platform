package com.sn.platform.module.assets.controller.admin.toolfile.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 计量工具设备资料分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ToolFilePageReqVO extends PageParam {

    @Schema(description = "计量工具id", example = "27097")
    private Long meteringToolId;

    @Schema(description = "文件名称", example = "李四")
    private String fileName;

    @Schema(description = "文件id", example = "24452")
    private Long fileId;

}
