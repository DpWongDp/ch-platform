package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.ElectricityStatisticsDTO;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 对外能源驾驶舱Api
 * @author LLD
 * @date 2025/2/17
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 能源驾驶舱")
public interface EnergyCockpitApi {

    String PREFIX = ApiConstants.PREFIX + "/cockpit";

    @GetMapping(PREFIX + "/statistics/dosage")
    @Operation(summary = "统计能耗用量（水、电）")
    CommonResult<ElectricityStatisticsDTO> statisticsDosage(@RequestParam("energyType") Integer energyType);

}
