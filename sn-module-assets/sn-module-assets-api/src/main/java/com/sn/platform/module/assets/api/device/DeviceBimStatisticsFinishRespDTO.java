package com.sn.platform.module.assets.api.device;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author lg
 */
@Schema(description = "管理后台 - 重点设备作业 Response VO")
@Data
@ToString(callSuper = true)
public class DeviceBimStatisticsFinishRespDTO {

    @Schema(description = "时间")
    private String date;

    @Schema(description = "完成数量")
    private BigDecimal finish;

    @Schema(description = "未完成数量")
    private BigDecimal toFinish;
}
