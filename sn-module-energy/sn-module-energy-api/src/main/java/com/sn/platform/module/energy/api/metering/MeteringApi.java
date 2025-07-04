package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.DeviceElectricityReqDTO;
import com.sn.platform.module.energy.api.metering.dto.EnergyLocationDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringReqDTO;
import com.sn.platform.module.energy.api.metering.dto.MeteringStatisticsRespDTO;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author lg
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 设备")
public interface MeteringApi {

    String PREFIX = ApiConstants.PREFIX + "/metering";

    @PostMapping(PREFIX + "/get-electricity")
    @Operation(summary = "统计产品或者设备的用电量(具体时间)")
    CommonResult<Double> getDeviceElectricity(@RequestBody DeviceElectricityReqDTO deviceElectricityReqDTO);

    @PostMapping(PREFIX + "/insert")
    @Operation(summary = "水电气入库")
    CommonResult<Boolean> insertMettering(@RequestBody List<MeteringReqDTO> createMeteringReqDTO);

    @GetMapping(PREFIX + "/overview/energy")
    @Operation(summary = "设备统计-能耗分析-根据日期类型统计能耗(图表)")
    CommonResult<List<MeteringStatisticsRespDTO>> overviewEnergy(@RequestParam("deviceCode")  String deviceCode);

    @GetMapping(PREFIX + "/level/config")
    @Operation(summary = "获取楼栋信息")
    CommonResult<List<EnergyLocationDTO>> levelConfig();

    @GetMapping(PREFIX + "/usage/config")
    @Operation(summary = "获取分项信息")
    CommonResult<List<EnergyLocationDTO>> usageConfig();
}
