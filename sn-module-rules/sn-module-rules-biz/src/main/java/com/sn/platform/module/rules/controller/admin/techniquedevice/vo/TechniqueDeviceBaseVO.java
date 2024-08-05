package com.sn.platform.module.rules.controller.admin.techniquedevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 生产工艺设备 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class TechniqueDeviceBaseVO {

    @Schema(description = "计划编号")
    private String planDetailCode;

    @Schema(description = "计划名称", example = "张三")
    private String planDetailName;

    @Schema(description = "设备id", example = "13743")
    private String deviceId;

    @Schema(description = "设备编码")
    private String deviceCode;
    
    @Schema(description = "关联设备名称")
    private String correlationDeviceName;

    @Schema(description = "设备属性ID", example = "23135")
    private String attributeId;

    @Schema(description = "属性标识符")
    private String attributeCode;

    @Schema(description = "属性名称", example = "王五")
    private String attributeName;

    @Schema(description = "数据类型", example = "1")
    private String deviceDataType;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "属性值")
    private String attribute;

}
