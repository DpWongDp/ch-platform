package com.sn.platform.module.assets.controller.admin.devicespacerelation.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备空间关系分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeviceSpaceRelationPageReqVO extends PageParam {

    @Schema(description = "设备ID", example = "13448")
    private String deviceId;

    @Schema(description = "位置ID", example = "14620")
    private String spaceId;

}
