package com.sn.platform.module.energy.controller.admin.devicedrawing.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 能源设备图纸关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceDrawingBaseVO {

    @Schema(description = "图纸名称", example = "张三")
    private String energyDrawingName;

    @Schema(description = "设备id", example = "25481")
    private Integer deviceId;

    @Schema(description = "附件信息")
    private String file;

    @Schema(description = "产品分类", example = "2")
    private Integer productType;

    @Schema(description = "文件类型(information_file_type)", example = "1")
    private Integer fileType;

}
