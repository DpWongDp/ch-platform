package com.sn.platform.module.security.controller.admin.weatherstation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 气象站属性记录 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeatherStationRespVO extends WeatherStationBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2677")
    private Long id;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
