package com.sn.platform.module.cockpit.controller.admin.cockpit;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.energy.api.metering.EnergyCockpitApi;
import com.sn.platform.module.energy.api.metering.dto.ElectricityStatisticsDTO;
import com.sn.platform.module.energy.api.metering.dto.HomeEnergyStatisticsRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 能源驾驶舱
 * @author LLD
 * @date 2025/2/17
 */
@Tag(name = "能源驾驶舱")
@RequestMapping("/cockpit/energy")
@RestController
@Validated
public class EnergyCockpitController {

    private final EnergyCockpitApi energyCockpitApi;

    public EnergyCockpitController(EnergyCockpitApi energyCockpitApi) {
        this.energyCockpitApi = energyCockpitApi;
    }

    @GetMapping("/statistics/dosage")
    @Operation(summary = "能耗统计-用能概况（水、电）")
    @PermitAll
    public CommonResult<ElectricityStatisticsDTO> statisticsDosage(@RequestParam("energyType") Integer energyType){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        return energyCockpitApi.statisticsDosage(energyType);
    }

    @GetMapping("/statistics/tendency")
    @Operation(summary = "能耗统计-用能趋势（水、电）")
    @PermitAll
    public CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsTendency(@RequestParam("energyType") Integer energyType,
                                                                                   @RequestParam("dateType") Integer dateType){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        return energyCockpitApi.statisticsTendencyValue(energyType,dateType);
    }

    @GetMapping("/statistics/compare")
    @Operation(summary = "能耗统计-用能对比（水、电）-近7日")
    @PermitAll
    public CommonResult<List<HomeEnergyStatisticsRespDTO>> statisticsCompare(@RequestParam("energyType") Integer energyType){
        // 目前只统计房建的，只有房建有能源数据
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(ChPlatformTenantEnum.F.getTenantId());
        return energyCockpitApi.statisticsCompare(energyType);
    }

}
