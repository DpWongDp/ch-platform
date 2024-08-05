package com.sn.platform.module.assets.controller.admin.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmFaultTypeRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.service.device.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 -低碳工厂-生产设备概览")
@RestController
@RequestMapping("/assets/device/overview")
@Validated
@Slf4j
public class DeviceOverviewController {

    @Resource
    private DeviceService deviceService;

    @GetMapping("/product-device-Count")
    @Operation(summary = "低碳工厂-生产设备概览-产品统计底下关联的设备数量")
    public CommonResult<List<DeviceProductCountRespVO>> getProductDeviceCount(String categoryCode) {
        List<DeviceProductCountRespVO> mapResult = deviceService.getProductDeviceCount(categoryCode);
        return success(mapResult);
    }

    @PostMapping("/product-device-status")
    @Operation(summary = "低碳工厂-生产设备概览-设备状态")
    public CommonResult<PageResult<DeviceDO>> getProductDeviceStatus(@Valid @RequestBody DevicePageReqVO pageVO) {
        PageResult<DeviceDO> mapResult = deviceService.getDevicePageOnCategoryCode(pageVO);
        return success(mapResult);
    }

    @GetMapping("/product-device-alarm-analysis")
    @Operation(summary = "低碳工厂-生产设备概览-今日告警分析")
    public CommonResult<ProductDeviceAlarmAnalysisRespVO> getProductDeviceAlarmAnalysis(String categoryCode) {
        ProductDeviceAlarmAnalysisRespVO mapResult = deviceService.getProductDeviceAlarmAnalysis(categoryCode);
        return success(mapResult);
    }

    @GetMapping("/product-device-alarm-fault-type")
    @Operation(summary = "低碳工厂-生产设备概览-告警故障类型(top10)")
    public CommonResult<List<EventAlarmFaultTypeRespVO>> getProductDeviceAlarmFaultType(Integer type, String categoryCode) {
        List<EventAlarmFaultTypeRespVO> mapResult = deviceService.getProductDeviceAlarmFaultType(type,categoryCode);
        return success(mapResult);
    }

    @PostMapping("/product-device-fault-analysis")
    @Operation(summary = "低碳工厂-生产设备概览-告警故障分析")
    public CommonResult<PageResult<DeviceFaultAnalysisRespVO>> getProductDeviceFaultAnalysis(@Valid @RequestBody DevicePageReqVO pageVO) {
        PageResult<DeviceFaultAnalysisRespVO> mapResult = deviceService.getProductDeviceFaultAnalysis(pageVO);
        return success(mapResult);
    }

    @GetMapping("/product-device-run-overview")
    @Operation(summary = "低碳工厂-生产设备概览-今日运行概览")
    public CommonResult<ProductDeviceRunRespVO> getProductDeviceRunOverview(String categoryCode) {
        ProductDeviceRunRespVO mapResult = deviceService.getProductDeviceRunOverview(categoryCode);
        return success(mapResult);
    }

    @PostMapping("/product-device-operation-monitoringn")
    @Operation(summary = "低碳工厂-生产设备概览-运行检测")
    public CommonResult<DeviceOperationMonitoringnRespVO> getProductDeviceOperationMonitoringn(@Valid @RequestBody DevicePageReqVO pageVO) {
        DeviceOperationMonitoringnRespVO mapResult = deviceService.getProductDeviceOperationMonitoringn(pageVO);
        return success(mapResult);
    }

    @GetMapping("/product-device-operation-past-month")
    @Operation(summary = "低碳工厂-生产设备概览-近一个月的能源趋势")
    public CommonResult<List<DeviceOperationPastMonthRespVO>> getProductDeviceOperationPastMonth(String categoryCode) {
        List<DeviceOperationPastMonthRespVO> mapResult = deviceService.getProductDeviceOperationPastMonth(categoryCode);
        return success(mapResult);
    }

    @GetMapping("/product-equipment-run-overview")
    @Operation(summary = "低碳工厂-生产设备概览-车间设备-运行状态")
    @Parameter(name = "categoryCode", description = "产品分类code", required = true)
    public CommonResult<List<DeviceProductCountRespVO>> getEquipmentRunOverview(String categoryCode) {
        List<DeviceProductCountRespVO> mapResult = deviceService.getEquipmentRunOverview(categoryCode);
        return success(mapResult);
    }

    @PostMapping("/product-equipment-operation-monitoringn")
    @Operation(summary = "低碳工厂-生产设备概览-车间设备-运行检测")
    @Parameter(name = "categoryCode", description = "产品分类code", required = true)
    public CommonResult<List<EquipmentOperationMonitoringnRespVO>> getEquipmentOperationMonitoringn(String categoryCode) {
        List<EquipmentOperationMonitoringnRespVO> mapResult = deviceService.getEquipmentOperationMonitoringn(categoryCode);
        return success(mapResult);
    }

    @GetMapping("/product-equipment-operation-past-month")
    @Operation(summary = "低碳工厂-生产设备概览-车间设备-告警故障分析(饼图)")
    @Parameter(name = "type", description = "查询类型(1.故障，2.告警)", required = true)
    @Parameter(name = "categoryCode", description = "产品分类code", required = true)
    public CommonResult<List<EquipmentOperationMonitoringnRespVO>> getEquipmentAlarmFaultAnalysis(Integer type,String categoryCode) {
        List<EquipmentOperationMonitoringnRespVO> mapResult = deviceService.getEquipmentAlarmFaultAnalysis(type,categoryCode);
        return success(mapResult);
    }
}
