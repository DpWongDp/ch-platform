package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 区域用能 Excel VO
 *
 * @author 广西文船
 */
@Data
public class MeteringDeviceRegionReqVO extends PageParam {
    @Schema(description = "统计周期类型(hour/day)")
    private String dateType;
    @Schema(description = "开始时间")
    private String startTime;
    @Schema(description = "结束时间")
    private String endTime;
    @Schema(description = "位置编码")
    private String localIds;
    @Schema(description = "对比类型(1.电,2水,3气)")
    private Integer type;
}
