package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 能耗报表 Excel VO
 *
 * @author 广西文船
 */
@Data
public class MeteringReportReqVO extends PageParam {
    @Schema(description = "设备类型")
    private int deviceType;
    @Schema(description = "设备名称")
    private String deviceName;
}
