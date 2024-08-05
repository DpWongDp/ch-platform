package com.sn.platform.module.assets.controller.admin.devicemodelhis;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisDeviceRespVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceModelHisStatisticRespVO;
import com.sn.platform.module.assets.controller.admin.devicemodelhis.vo.DeviceRunStatusRespVO;
import com.sn.platform.module.assets.service.devicemodelhis.DeviceModelHisService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 设备历史数据统计")
@RestController
@RequestMapping("/assets/device-model-his")
@Validated
public class DeviceModelHisAnalysisController {

    @Resource
    private DeviceModelHisService deviceModelHisService;

    @GetMapping("/device-run-statistics")
    @Operation(summary = "设备运行数据")
    public CommonResult<DeviceModelHisStatisticRespVO> deviceRunStatistics(String deviceCode) {
        return success(deviceModelHisService.deviceRunStatistics(deviceCode));
    }

    @PostMapping("/device-run-status")
    @Operation(summary = "运行状态")
    public CommonResult<List<DeviceRunStatusRespVO>> deviceRunStatus(String deviceCode, String type) {
        return success(deviceModelHisService.deviceRunStatus(deviceCode,type));
    }

    @PostMapping("/device-run-trend")
    @Operation(summary = "运行趋势")
    public CommonResult<List<DeviceModelHisDeviceRespVO>> deviceRunTrend(String deviceCode, String date,String modelType) {
        return success(deviceModelHisService.deviceRunTrend(deviceCode, date,modelType));
    }

    @PostMapping("/device-run-trend-date")
    @Operation(summary = "运行趋势(根据所传入的时间)")
    public CommonResult<List<DeviceModelHisDeviceRespVO>> deviceRunTrendByDate(String deviceCode, String startdate,String endTime,String modelType) {
        return success(deviceModelHisService.deviceRunTrendByDate(deviceCode, startdate,endTime,modelType));
    }
}
