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

    @Schema(description = "多个产品编号（逗号分割）")
    private String productCodes;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "空间名称")
    private String spaceName;

    @Schema(description = "空间id")
    private String spaceId;

    @Schema(description = "类型")
    private Integer type;

    @Schema(description = "产品分类编码")
    private String productCategoryCode;
}
