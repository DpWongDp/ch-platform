package com.sn.platform.module.assets.api.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.dto.DeviceBimSpaceStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCountRespDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * 生产设备概览
 * @author LLD
 * @date 2024/1/12
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 生产设备概览")
public interface DeviceOverviewApi {

    String PREFIX = ApiConstants.PREFIX + "/device/overview";

    @GetMapping(PREFIX+"/product-device-count")
    @Operation(summary = "低碳工厂-生产设备概览-产品统计底下关联的设备数量")
    CommonResult<List<DeviceProductCountRespDTO>> getProductDeviceCount(@RequestParam("categoryCode") String categoryCode);
    @GetMapping(PREFIX+"/product-device-job-statistics")
    @Operation(summary = "低碳工厂-生产设备概览-BIM重点设备作业统计")
    CommonResult<List<DeviceBimStatisticsRespDTO>> getProductDeviceStatistics(@RequestParam("categoryCode") String categoryCode);
    @GetMapping(PREFIX+"/product-device-space-statistics")
    @Operation(summary = "低碳工厂-生产设备概览-BIM设备分区统计")
    CommonResult<List<DeviceBimSpaceStatisticsRespDTO>> getProductDeviceSpaceStatistics(@RequestParam("categoryCode") String categoryCode);

    @GetMapping(PREFIX+"/product-device-alarm-statistics")
    @Operation(summary = "低碳工厂-生产设备概览-BIM设备故障告警")
    CommonResult<List<DeviceBimStatisticsRespDTO>> getProductDeviceAlarmAnalysis(@RequestParam("categoryCode") String categoryCode);

    @GetMapping(PREFIX + "/deviceAnalysis/countDeviceRunStatusByDeviceTypes")
    @Operation(summary = "根据设备类型及区域编码统计设备在线/离线状况")
    @Parameter(name = "tenantId", description = "租户ID", required = true)
    @Parameter(name = "deviceTypeCodes", description = "设备类型编码", required = true)
    CommonResult<List<DeviceBimStatusDTO>> countDeviceRunStatusByDeviceTypes(@RequestParam(value = "tenantId", required = false) String tenantId,
                                                                             @RequestParam(value = "deviceTypeCodes", required = false) List<String> deviceTypeCodes);
}
