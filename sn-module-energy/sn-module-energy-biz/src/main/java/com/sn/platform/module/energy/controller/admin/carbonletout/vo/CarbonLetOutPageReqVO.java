package com.sn.platform.module.energy.controller.admin.carbonletout.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 碳排放管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CarbonLetOutPageReqVO extends PageParam {

    @Schema(description = "统计时间")
    private String countTime;

    @Schema(description = "设备类型", example = "2")
    private Integer deviceType;

    @Schema(description = "能源类型", example = "2")
    private Integer energyType;

    @Schema(description = "统计类型", example = "active:活动数据 device:设备排放 默认:device")
    private String countType;
}
