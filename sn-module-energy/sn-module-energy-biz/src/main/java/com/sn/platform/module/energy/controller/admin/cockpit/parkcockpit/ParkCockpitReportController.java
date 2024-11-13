package com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit;


import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.BuildingEnergyUsageVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.EnergyTrendAnalysisRespVO;
import com.sn.platform.module.energy.service.cockpit.ParkCockpitReportServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <h1>能效驾驶舱-园区侧报表</h1>
 **/

@Tag(name = "能效驾驶舱-园区侧报表")
@Validated
@RequestMapping("/energy/cockpit/report/park")
@RestController
public class ParkCockpitReportController {
    @Resource
    private ParkCockpitReportServiceImpl parkCockpitService;

    @PostMapping("/energy-overview")
    @Operation(summary = "用水用电概况")
    @Parameter(name = "reqVO", description = "查询参数", required = true)
    public CommonResult<List<BuildingEnergyUsageVO>> getBuildingEnergyUsage(
            @RequestBody EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getBuildingEnergyUsage(reqVO));
    }


    @PostMapping("/energy-trend")
    @Operation(summary = "用水用电趋势")
    @Parameter(name = "reqVO", description = "查询参数", required = true)
    public CommonResult<List<EnergyTrendAnalysisRespVO>> getEnergyTrendAnalysis(
            @RequestBody EnergyGroupCountReqVO reqVO) {
        return CommonResult.success(parkCockpitService.getEnergyTrendAnalysis(reqVO));
    }

}
