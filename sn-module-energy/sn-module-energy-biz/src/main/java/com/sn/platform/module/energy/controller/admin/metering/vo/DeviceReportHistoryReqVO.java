package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 历史抄表 VO
 */
@Data
public class DeviceReportHistoryReqVO extends PageParam {

    @Schema(description = "当前层级id")
    private Long id;

    @Schema(description = "统计周期类型")
    private String dateType;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;

    private Long parentId;

    @Schema(description = "设备编码")
    private List<String> deviceIds;

    @Schema(description = "设备名字")
    private String deviceName;

    @Schema(description = "对比类型(1.电,2水,3气)")
    private Integer type;
}
