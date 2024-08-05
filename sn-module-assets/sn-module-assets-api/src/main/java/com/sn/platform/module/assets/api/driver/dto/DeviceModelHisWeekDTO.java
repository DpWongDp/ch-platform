package com.sn.platform.module.assets.api.driver.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author LLD
 * @date 2023/7/12
 */
@Schema(description ="近7日历史设备物模型记录dto")
@Data
public class DeviceModelHisWeekDTO {

    @Schema(name ="设备code")
    private String deviceCode;

    @Schema(name ="物模型code")
    private String attr;

    @Schema(name ="开始时间")
    private String startTime;

    @Schema(name ="结束时间")
    private String endTime;
}
