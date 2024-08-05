package com.sn.platform.module.assets.controller.admin.eventalarm.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 设备管理告警 Request VO")
@Data
public class EventAlarmSpacePageReqVO extends PageParam {
    @Schema(description = "空间id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28154")
    private Long spaceId;

}
