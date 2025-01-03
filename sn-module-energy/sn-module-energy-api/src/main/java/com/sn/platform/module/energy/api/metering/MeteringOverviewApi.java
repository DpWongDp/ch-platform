package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.EnergyUsageOverViewDTO;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 能耗概览API
 * @author LLD
 * @date 2024/1/12
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 能耗概览API")
public interface MeteringOverviewApi {

    String PREFIX = ApiConstants.PREFIX + "/metering-overview";

    @GetMapping(PREFIX + "/energy-overview")
    @Operation(summary = "区域-用水用电概况")
    CommonResult<List<EnergyUsageOverViewDTO>> getBuildingEnergyUsage(@RequestParam("energyType") Integer energyType,
                                                                      @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                                                      @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    @GetMapping(value = PREFIX + "/time-energy")
    @Operation(summary = "时间-用水用电概况", description = "根据时间维度获取用能情况")
    CommonResult<List<EnergyUsageOverViewDTO>> getTimeEnergyUsage(@RequestParam("energyType") Integer energyType,
                                                                  @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                                                  @RequestParam(value = "endTime", required = false) LocalDateTime endTime,
                                                                  @RequestParam(value = "tenantId", required = false) Long tenantId);
}
