package com.sn.platform.module.rules.controller.admin.devicerule.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 设备规则 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class DeviceRuleBaseVO {

    @Schema(description = "告警编码")
    private String code;

    @Schema(description = "规则名称")
    private String name;
    
    @Schema(description = "设备ID")
    private Long deviceId;

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "关联设备名称")
    private String deviceName;

    @Schema(description = "状态")
    private Byte enabled;

}
