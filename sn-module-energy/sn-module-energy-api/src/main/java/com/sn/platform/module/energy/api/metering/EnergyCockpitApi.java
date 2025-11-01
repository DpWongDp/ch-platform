package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.ElectricityStatisticsDTO;
import com.sn.platform.module.energy.api.metering.dto.HomeEnergyStatisticsRespDTO;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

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
    @Operation(summary = "能耗统计-用电概况（水、电）")
    CommonResult<ElectricityStatisticsDTO> statisticsDosage(@RequestParam("energyType") Integer energyType);

    @GetMapping(PREFIX + "/statistics/tendency")
    @Operation(summary = "能耗统计-用电趋势（水、电）")
    CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsTendencyValue(@RequestParam("energyType") Integer energyType,
                                                                            @RequestParam("dateType") Integer dateType);

    @GetMapping(PREFIX + "/statistics/compare")
    @Operation(summary = "能耗统计-用能对比（水、电）-近7日")
    CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsCompare(@RequestParam("energyType") Integer energyType);


    @PostMapping(PREFIX + "/statistics/statisticsValue")
    @Operation(summary = "统计的能耗信息")
    CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsValue(@RequestParam("energyType") Integer energyType,
                                                                   @RequestParam("histogram") String histogram);
}
