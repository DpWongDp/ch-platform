package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 分项用能配置 Excel 导出 Request VO，参数和 SubitemDeviceRelationPageReqVO 是一致的")
@Data
public class SubitemDeviceRelationExportReqVO {

    @Schema(description = "分项ID", example = "11887")
    private Long subitemId;

    @Schema(description = "设备名称", example = "938")
    private Long deviceId;

    @Schema(description = "类型(1电表,2水表,3气表)", example = "1")
    private Integer type;

}
