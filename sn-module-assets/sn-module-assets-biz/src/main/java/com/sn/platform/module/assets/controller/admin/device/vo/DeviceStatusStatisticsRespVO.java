package com.sn.platform.module.assets.controller.admin.device.vo;

import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备状态统计 Response VO类
 * @date 2024/11/1
 */
@Data
@Builder
@Schema(description = "设备状态统计 Response VO类")
public class DeviceStatusStatisticsRespVO {

    @Schema(description = "租户id")
    private Long tenantId;

    @Schema(description = "统计信息")
    private List<DeviceStatisticsResultDTO> statistics;

}
