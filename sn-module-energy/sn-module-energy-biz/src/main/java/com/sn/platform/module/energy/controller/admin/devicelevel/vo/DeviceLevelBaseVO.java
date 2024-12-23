package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 仪表层级配置管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceLevelBaseVO {

    @Schema(description = "设备ID", example = "4123")
    private String deviceId;

    @Schema(description = "设备名称", example = "张三")
    private String deviceName;

    @Schema(description = "父节点ID", example = "8858")
    private Long parentId;

    @Schema(description = "父节点名称", example = "芋艿")
    private String parentName;

    @Schema(description = "设备类型(1电表，2水表)", example = "1")
    private Integer type;

    @Schema(description = "设备用途")
    private String remarks;

    @Schema(description = "设备code")
    private String deviceCode;
}
