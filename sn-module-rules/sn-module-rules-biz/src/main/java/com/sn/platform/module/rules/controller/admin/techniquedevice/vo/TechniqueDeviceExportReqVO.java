package com.sn.platform.module.rules.controller.admin.techniquedevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 生产工艺设备 Excel 导出 Request VO，参数和 TechniqueDevicePageReqVO 是一致的")
@Data
public class TechniqueDeviceExportReqVO {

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
