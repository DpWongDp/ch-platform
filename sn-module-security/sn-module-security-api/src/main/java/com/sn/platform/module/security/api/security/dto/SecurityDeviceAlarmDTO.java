package com.sn.platform.module.security.api.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Data
@ToString(callSuper = true)
public class SecurityDeviceAlarmDTO {

    @Schema(description = "开始时间")
    private LocalDateTime startTime;
    @Schema(description = "结束时间")
    private LocalDateTime endTime;
    @Schema(description = "设备编号")
    private String deviceCode;
    @Schema(description = "设备类型(低碳告警规则类型)")
    private String deAlarmType;
    @Schema(description = "父级告警类型")
    private String deParentType;
    @Schema(description = "设备产品列表")
    private List<Long> deviceProductList;
    @Schema(description = "设备位置")
    private String deviceSpaceId;
}
