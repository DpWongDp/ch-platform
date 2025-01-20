package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分析用能配置和设备关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SubitemDeviceRelationBaseVO {

    @Schema(description = "分项ID", example = "28712")
    private Long subitemId;

    @Schema(description = "设备ID", example = "21833")
    private String deviceId;

    @Schema(description = "设备名称")
    private String deviceName;

}
