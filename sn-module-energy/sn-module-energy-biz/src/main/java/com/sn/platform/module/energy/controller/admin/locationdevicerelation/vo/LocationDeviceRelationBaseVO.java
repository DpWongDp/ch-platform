package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 区域用能配置和设备关联 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class LocationDeviceRelationBaseVO {

    @Schema(description = "区域ID", example = "28712")
    private String locationId;

    @Schema(description = "设备ID", example = "21833")
    private Long deviceId;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "设备类型(1电表,2水表,3气表)", example = "1")
    private Integer type;

}
