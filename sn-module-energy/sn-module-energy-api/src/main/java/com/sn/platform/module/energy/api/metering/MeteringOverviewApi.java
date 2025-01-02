package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.EnergyGroupCountReqDTO;
import com.sn.platform.module.energy.api.metering.dto.EnergyUsageOverViewDTO;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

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

    @PostMapping(PREFIX + "/energy-overview")
    @Operation(summary = "用水用电概况")
    CommonResult<List<EnergyUsageOverViewDTO>> getBuildingEnergyUsage(EnergyGroupCountReqDTO reqDTO);
}
