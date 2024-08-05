package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 分项用能配置分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SubitemDeviceRelationPageReqVO extends PageParam {

    @Schema(description = "分项ID", example = "11887")
    private Long subitemId;

    @Schema(description = "设备名称", example = "938")
    private Long deviceId;

    @Schema(description = "类型(1电表,2水表,3气表)", example = "1")
    private Integer type;

}
