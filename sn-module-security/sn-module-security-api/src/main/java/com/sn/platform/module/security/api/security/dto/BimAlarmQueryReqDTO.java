package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BimAlarmQueryReqDTO {

    @Schema(description = "区域编号（'D'洞库，'F'房建）")
    @NotBlank(message = "区域编号不能为空")
    private String deviceLocationCode;

    @Schema(description = "开始时间")
    @NotBlank(message = "开始时间不能为空")
    private String startTime;

    @Schema(description = "结束时间")
    @NotBlank(message = "结束时间不能为空")
    private String endTime;

    @Schema(description = "警报类型（YNAlarm用能警报，XFAlarm消防警报，AFAlarm安防警报，DEVAlarm设备报警）")
    private String alarmType;

    private String categoryCode;
}
