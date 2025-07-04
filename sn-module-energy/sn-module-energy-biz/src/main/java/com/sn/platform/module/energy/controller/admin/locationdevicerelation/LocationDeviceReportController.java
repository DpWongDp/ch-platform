package com.sn.platform.module.energy.controller.admin.locationdevicerelation;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceBannerRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportRespVO;
import com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo.*;
import com.sn.platform.module.energy.service.locationdevicerelation.LocationDeviceReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * <h1>区域用能报表相关</h1>
 * @author laona
 * @since 2024-05-20
 */
@Tag(name = "管理后台 - 区域用能报表相关")
@RestController()
@RequestMapping("/energy/location-device/report/")
@Slf4j
public class LocationDeviceReportController {
    
    @Resource
    private LocationDeviceReportService reportService;
    
    @PostMapping("/banner")
    @Operation(summary = "固定统计 Banner")
    public CommonResult<LocationDeviceBannerRespVO> getBanner(@Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return success(reportService.getFixedBanner(reportReqVO));
    }
    
    @PostMapping("/list")
    @Operation(summary = "获取数据列表")
    public CommonResult<LocationDeviceReportRespVO> getDataList(@Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return success(reportService.getDataList(reportReqVO));
    }
    
    @GetMapping("/export-excel")
    @Operation(summary = "导出数据 Excel")
    public void exportDeviceModelHisExcel(@Valid LocationDeviceReportReqVO reportReqVO,
                                          HttpServletResponse response) throws IOException {
        LocationDeviceReportRespVO datas = reportService.getDataList(reportReqVO);
        List<LocationDeviceReportDataExcelVO> exportDataList = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(datas) && CollectionUtil.isNotEmpty(datas.getList())){
            //若没有数据，则导出只有表头的excel
            exportDataList = datas.getList().stream()
                    .map(d -> BeanUtil.copyProperties(d, LocationDeviceReportDataExcelVO.class))
                    .collect(Collectors.toList());
        }
        // 导出 Excel
        ExcelUtils.write(response, "区域用能数据.xls", "数据", LocationDeviceReportDataExcelVO.class, exportDataList);
    }
    
    @Operation(summary = "区域用能分析-用电量")
    @PostMapping("/analysis/electric/total")
    public CommonResult<LocationDeviceReportDimensionRespVO> getElectricTotal(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTotal(reportReqVO));
    }
    
    @Operation(summary = "区域用能分析-用电成本")
    @PostMapping("/analysis/electric/cost")
    public CommonResult<LocationDeviceReportDimensionRespVO> getElectricCost(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricCost(reportReqVO));
    }
    
    @Operation(summary = "区域用能分析-用能预警")
    @PostMapping("/analysis/electric/alarm")
    public CommonResult<LocationDeviceReportDimensionRespVO> getElectricAlarm(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        // TODO: 区域用能分析-用能预警
        log.error("当前接口尚未开发: 区域用能分析-用能预警");
        return CommonResult.error(200,"当前接口尚未开发");
        // throw ServiceExceptionUtil.exception("当前接口尚未开发: 区域用能分析-用能预警");
    }
    
    @Operation(summary = "区域用能分析-能耗趋势")
    @PostMapping("/analysis/electric/trend")
    public CommonResult<LocationDeviceReportTrendRespVO> getElectricTrend(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTrend(reportReqVO));
    }
    
    @Operation(summary = "区域用能分析-峰平谷占比")
    @PostMapping("/analysis/electric/by-use-type")
    public CommonResult<List<DimensionVO>> getElectricByUnitPrice(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricByUnitPrice(reportReqVO));
    }
    
    @Operation(summary = "区域用能分析-区域能耗占比")
    @PostMapping("/analysis/electric/usage-rate")
    public CommonResult<List<DimensionVO>> getElectricUsageRate(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricUsageRate(reportReqVO));
    }
    
    @Operation(summary = "区域用能分析-区域费用占比")
    @PostMapping("/analysis/electric/cost-rate")
    public CommonResult<List<DimensionVO>> getElectricCostRate(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricCostRate(reportReqVO));
    }
    
    @Operation(summary = "区域用能分析-区域能耗排行（展示全部车间）")
    @PostMapping("/analysis/electric/usage-ranking/{timeType}")
    public CommonResult<List<DimensionVO>> getElectricUsageRanking(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO,
            @NotNull(message = "参数[timeType]不能为空， 总量0/峰电1/平电2/谷电3") @PathVariable(name = "timeType") Integer timeType) {
        return CommonResult.success(reportService.getElectricUsageRanking(reportReqVO, timeType));
    }
    
    @Operation(summary = "区域用能分析-区域费用排行（展示全部车间）")
    @PostMapping("/analysis/electric/cost-ranking/{timeType}")
    public CommonResult<List<DimensionVO>> getElectricCostRanking(
            @Valid @RequestBody LocationDeviceReportReqVO reportReqVO,
            @NotNull(message = "参数[timeType]不能为空， 总量0/峰电1/平电2/谷电3") @PathVariable(name = "timeType") Integer timeType) {
        return CommonResult.success(reportService.getElectricCostRanking(reportReqVO, timeType));
    }
    
    @Operation(summary = "峰平谷分析-总量（banner）")
    @PostMapping("/analysis/electric-type/total")
    public CommonResult<LocationDeviceReportElectricTypeTotalRespVO> getElectricTypeTotal(
            @Valid @RequestBody LocationDeviceReportElectricTypeReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTypeTotal(reportReqVO));
    }
    
    @Operation(summary = "峰平谷分析-能耗占比")
    @PostMapping("/analysis/electric-type/usage-rate")
    public CommonResult<List<DimensionVO>> getElectricTypeByUsageRate(
            @Valid @RequestBody LocationDeviceReportElectricTypeReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTypeByUsageRate(reportReqVO));
    }
    
    @Operation(summary = "峰平谷分析-费用占比")
    @PostMapping("/analysis/electric-type/cost-rate")
    public CommonResult<List<DimensionVO>> getElectricTypeByCostRate(
            @Valid @RequestBody LocationDeviceReportElectricTypeReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTypeByCostRate(reportReqVO));
    }
    
    @Operation(summary = "峰平谷分析-能耗趋势")
    @PostMapping("/analysis/electric-type/usage-trend")
    public CommonResult<LocationDeviceReportElectricTypeTrendRespVO> getElectricTypeByUsageTrend(
            @Valid @RequestBody LocationDeviceReportElectricTypeReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTypeByUsageTrend(reportReqVO));
    }
    
    @Operation(summary = "峰平谷分析-费用趋势")
    @PostMapping("/analysis/electric-type/cost-trend")
    public CommonResult<LocationDeviceReportElectricTypeTrendRespVO> getElectricTypeByCostTrend(
            @Valid @RequestBody LocationDeviceReportElectricTypeReqVO reportReqVO) {
        return CommonResult.success(reportService.getElectricTypeByCostTrend(reportReqVO));
    }
}
