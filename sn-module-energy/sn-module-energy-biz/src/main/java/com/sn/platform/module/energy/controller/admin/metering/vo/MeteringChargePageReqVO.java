package com.sn.platform.module.energy.controller.admin.metering.vo;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 充电桩系统-效益统计、充电统计分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MeteringChargePageReqVO extends PageParam {

    @Schema(description = "hour/day/month/year")
    @NotNull(message = "统计类型不能为空")
    private String dateType;

    @Schema(description = "开始时间（2023-01-01 00:00:00）")
    @NotNull(message = "开始时间（2023-01-01 00:00:00）不能为空")
    private String beginTime;

    @Schema(description = "结束时间（2023-01-01 00:00:00）")
    @NotNull(message = "结束时间（2023-01-01 00:00:00）不能为空")
    private String endTime;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "充电桩类型（productCode（电动车ELECTRIC_VEHICLES  电瓶车ELECTRIC_SCOOTER ））")
    private String productCode;

}
