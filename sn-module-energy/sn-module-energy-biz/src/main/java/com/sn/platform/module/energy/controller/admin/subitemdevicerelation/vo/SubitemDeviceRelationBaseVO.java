package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分项用能配置 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class SubitemDeviceRelationBaseVO {

    @Schema(description = "分项ID", example = "11887")
    private Long subitemId;

    @Schema(description = "设备名称", example = "938")
    private Long deviceId;

    @Schema(description = "类型(1电表,2水表,3气表)", example = "1")
    private Integer type;

}
