package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 电表,水表,气表用能 Excel VO
 *
 * @author 广西文船
 */
@Data
public class MeteringDeviceReqVO extends PageParam {

    @Schema(description = "设备编码")
    private String deviceCode;

    @Schema(description = "位置编码")
    private String spaceId;

    @Schema(description = "产品id")
    private String productCode;

    @Schema(description = "工艺名称")
    private Long processId;

    @Schema(description = "统计周期类型(hour/day)")
    private String dateType;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

}
