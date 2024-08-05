package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CarbonReduceTendencyCountVO;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.CountDeviceTypeVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.service.metering.MeteringPhotovoltaicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 驾驶舱-能源态势")
@RestController
@RequestMapping("/energy/metering/charge/gf/overview")
@Validated
public class MeteringChargeOverviewElectController {

    @Resource
    private MeteringPhotovoltaicService meteringPhotovoltaicService;

    @GetMapping("/basic/information")
    @Operation(summary = "光伏系统-基础信息")
    public CommonResult<MeteringOverviewBaseInformationVO> basicInformationOverview() {
        return success(meteringPhotovoltaicService.basicInformationOverview());
    }

    @GetMapping("/elect/static")
    @Operation(summary = "发电量统计")
    @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
    public CommonResult<MeteringCommonProportionDataRespVO> electStaticOverview(@RequestParam("dateType") String dateType) {
        return success(meteringPhotovoltaicService.electStaticOverview(dateType));
    }

    @GetMapping("/basic/charge/information")
    @Operation(summary = "充电桩系统-基础信息")
    public CommonResult<MeteringOverviewChargeInformationVO> chargeInform() {
        return success(meteringPhotovoltaicService.chargeInform());
    }

    @GetMapping("/inverter/status")
    @Operation(summary = "充电桩系统-充电桩充电量统计")
    @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
    public CommonResult<MeteringCommonProportionDataRespVO> inverterStatusOverview(@RequestParam("dateType") String dateType) {
        return success(meteringPhotovoltaicService.inverterStatusOverview(dateType));
    }

    @GetMapping("/count/energy-use")
    @Operation(summary = "报表-电、水、气本月用量统计")
    @Parameter(name = "gasType", description = "气类型，3二氧化碳 4压缩空气 5氧气 6天然气 不传则为所有气总和")
    public CommonResult<EnergyMonthElectWaterGasVO> countEnergyToMonth(@RequestParam(value = "gasType", required = false)
                                                                                   Integer gasType){
        return success(meteringPhotovoltaicService.countEnergyToMonth(gasType));
    }

    @GetMapping("/count/energy-expend-analyze")
    @Operation(summary = "报表-能耗分析")
    @Parameter(name = "energyType", description = "能源类型，对应字典energy_type")
    public CommonResult<EnergyExpendAnalyzeVO> countExpendAnalyze(@RequestParam(value = "energyType") Integer energyType){
        return success(meteringPhotovoltaicService.countExpendAnalyze(energyType));
    }

    @GetMapping("/count/energy-expend-tendency")
    @Operation(summary = "报表-能耗趋势")
    public CommonResult<CarbonReduceTendencyCountVO> countExpendTendency(ExpendTendencyReqVO reqVO){
        return success(meteringPhotovoltaicService.countExpendTendency(reqVO));
    }

    @GetMapping("/count/energy-expend-space")
    @Operation(summary = "报表-区域能耗排行")
    public CommonResult<List<CountDeviceTypeVO>> countExpendSpace(ExpendTendencyReqVO reqVO){
        return success(meteringPhotovoltaicService.countExpendSpace(reqVO));
    }

    @GetMapping("/count/energy-expend-efficiency")
    @Operation(summary = "报表-能效分析")
    public CommonResult<EnergyExpendAnalyzeVO> countExpendEfficiency(){
        return success(meteringPhotovoltaicService.countExpendEfficiency());
    }

    @GetMapping("/count/energy-cost")
    @Operation(summary = "报表-能源费用分布")
    @Parameter(name = "dateType", description = "year:本年 month:本月 默认:month", required = true, example = "month")
    public CommonResult<List<CountDeviceTypeVO>> countEnergyCost(@RequestParam("dateType") String dateType){
        return success(meteringPhotovoltaicService.countEnergyCost(dateType));
    }

}
