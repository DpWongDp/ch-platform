package com.sn.platform.module.energy.controller.admin.devicelevel.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 仪表层级配置管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DevicePageReqVO extends PageParam {
    @Schema(description = "多个产品编号（逗号分割）", example = "22905")
    private String productCodes;
    @Schema(description = "设备名称", example = "22905")
    private String deviceName;
    @Schema(description = "空间名称", example = "22905")
    private String spaceName;
    @Schema(description = "空间id", example = "22905")
    private Integer spaceId;
    @Schema(description = "类型", example = "22905")
    private Integer type;
}
