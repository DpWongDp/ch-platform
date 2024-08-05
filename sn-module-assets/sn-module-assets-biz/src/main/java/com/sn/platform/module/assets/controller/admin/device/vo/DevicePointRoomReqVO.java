package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 设备房信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DevicePointRoomReqVO extends PageParam {
    @Schema(description = "区域id", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long spaceId;
    @Schema(description = "区域名字", requiredMode = Schema.RequiredMode.REQUIRED)
    private String spaceName;
    @Schema(description = "区域Code", requiredMode = Schema.RequiredMode.REQUIRED)
    private String spaceCode;
}
