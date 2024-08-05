package com.sn.platform.module.energy.controller.admin.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.page.EnergyPageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.service.metering.MeteringChargeStationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 - 充电桩系统-运行概览、效益统计、发电量统计、设备监测")
@RestController
@RequestMapping("/energy/metering/change/overview")
@Validated
public class MeteringChargeStationController {

    @Resource
    private MeteringChargeStationService meteringChargeStationService;

    @GetMapping("/basic/information")
    @Operation(summary = "基础信息")
    public CommonResult<MeteringChargeBaseInformationVO> basicInformation() {
        return success(meteringChargeStationService.basicInformation());
    }

    @GetMapping("/elect/static")
    @Operation(summary = "充电量统计")
    public CommonResult<MeteringElectStaticVO> electStatic() {
        return success(meteringChargeStationService.electStatic());
    }

    @GetMapping("/charge/trend")
    @Operation(summary = "充电趋势")
    @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
    public CommonResult<MeteringCommonProportionDataRespVO> chargeTrend(@RequestParam("dateType") String dateType) {
        return success(meteringChargeStationService.chargeTrend(dateType));
    }

    @GetMapping("/charge/status")
    @Operation(summary = "充电桩状态")
    @Parameter(name = "productCode", description = "充电桩产品模版code", required = true, example = "nbq")
    public CommonResult<MeteringChargeStatusVO> chargeStatus(@RequestParam("productCode") String productCode) {
        return success(meteringChargeStationService.charge(productCode));
    }

    @GetMapping("/elect/charge/hour")
    @Operation(summary = "充电时长")
    @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
    public CommonResult<MeteringCommonProportionDataRespVO> chargeElectHour(@RequestParam("dateType") String dateType) {
        return success(meteringChargeStationService.chargeElectHour(dateType));
    }

    @GetMapping("/charge/past/top")
    @Operation(summary = "近30天充电TOP5")
    public CommonResult<List<MeteringChargeTopVO>> chargePastTop5(String productCode) {
        return success(meteringChargeStationService.chargePastTop5(productCode));
    }

    @GetMapping("/power/charge/revenue")
    @Operation(summary = "充电收益")
    @Parameter(name = "dateType", description = "month/year", required = true, example = "month")
    public CommonResult<MeteringCommonProportionDataRespVO> powerChargeRevenue(@RequestParam("dateType") String dateType) {
        return success(meteringChargeStationService.powerChargeRevenue(dateType));
    }
    
    @GetMapping("/equipment/monitoring")
    @Operation(summary = "设备监测")
    public CommonResult<List<MeteringChargeMonitoringRespVO>> equipmentMonitoring(MeteringEquipmentMonitoringVO equipmentMonitoringVO) {
        return success(meteringChargeStationService.equipmentMonitoring(equipmentMonitoringVO));
    }

    @GetMapping("/power/charge/statistics")
    @Operation(summary = "充电统计")
    @PreAuthorize("@ss.hasPermission('energy:enegy-charge:query')")
    public CommonResult<EnergyPageResult<MeteringChargeStaticVO>> chargeStatistics(@Valid MeteringChargePageReqVO pageVO) {
        return success(meteringChargeStationService.chargeStatistics(pageVO));
    }

    @GetMapping("/power/charge/statistics/overview")
    @Operation(summary = "充电统计汇总")
    @PreAuthorize("@ss.hasPermission('energy:enegy-charge:query')")
    public CommonResult<MeteringChargeStaticVO> chargeStatisticsOverview(@Valid MeteringChargePageReqVO pageVO) {
        return success(meteringChargeStationService.chargeStatisticsOverview(pageVO));
    }

    @GetMapping("/power/charge/export-excel")
    @Operation(summary = "充电统计导出 Excel")
    @PreAuthorize("@ss.hasPermission('energy:enegy-charge:export')")
    @OperateLog(type = EXPORT)
    public void chargeStatisticsExport(MeteringChargePageReqVO exportReqVO,
                                           HttpServletResponse response) throws IOException {
        List<MeteringChargeStaticVO> data = meteringChargeStationService.chargeStatisticsExport(exportReqVO);
        ExcelUtils.write(response, "充电统计导出.xls", "数据", MeteringChargeStaticVO.class, data);
    }

    @GetMapping("/benefit/statistics")
    @Operation(summary = "效益统计")
    @PreAuthorize("@ss.hasPermission('energy:benefit-statistics:query')")
    public CommonResult<EnergyPageResult<MeteringChargeBenefitStaticVO>> electBenefitStatic(@Valid MeteringChargePageReqVO pageVO) {
        return success(meteringChargeStationService.electBenefitStatic(pageVO));
    }

    @GetMapping("/benefit/statistics/overview")
    @Operation(summary = "效益统计汇总")
    @PreAuthorize("@ss.hasPermission('energy:benefit-statistics:query')")
    public CommonResult<MeteringChargeBenefitStaticVO> electBenefitStaticOverview(@Valid MeteringChargePageReqVO pageVO) {
        return success(meteringChargeStationService.electBenefitStaticOverview(pageVO));
    }


    @GetMapping("/benefit/statistics/export-excel")
    @Operation(summary = "效益统计导出 Excel")
    @PreAuthorize("@ss.hasPermission('energy:benefit-statistics:export')")
    @OperateLog(type = EXPORT)
    public void electBenefitStaticExport(MeteringChargePageReqVO exportReqVO,
                                         HttpServletResponse response) throws IOException {
        List<MeteringChargeBenefitStaticVO> data = meteringChargeStationService.electBenefitStaticExport(exportReqVO);
        ExcelUtils.write(response, "效益统计导出.xls", "数据", MeteringChargeBenefitStaticVO.class, data);
    }

    @GetMapping("/benefit/statistics/top")
    @Operation(summary = "效益统计汇总top5")
    public CommonResult<List<MeteringChargeFeeTopVO>> electBenefitStaticTop(@Valid MeteringChargePageReqVO pageVO) {
        return success(meteringChargeStationService.electBenefitStaticTop(pageVO));
    }

}
