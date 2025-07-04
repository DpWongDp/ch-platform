package com.sn.platform.module.energy.api.metering;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.energy.api.metering.dto.*;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationEnergyUsageRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationSubitemEnergyUsageRespVO;
import com.sn.platform.module.energy.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 能耗概览API
 * @author LLD
 * @date 2024/1/12
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 能耗概览API")
public interface MeteringOverviewApi {

    String PREFIX = ApiConstants.PREFIX + "/metering-overview";

    @GetMapping(PREFIX + "/energy-overview")
    @Operation(summary = "区域-用水用电总概况")
    CommonResult<List<EnergyUsageOverViewDTO>> getBuildingEnergyUsage(@RequestParam("energyType") Integer energyType,
                                                                      @RequestParam(value = "startTime", required = false)
                                                                      @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
                                                                      @RequestParam(value = "endTime", required = false)
                                                                      @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime);
    @GetMapping(PREFIX + "/energy-overview-itemization")
    @Operation(summary = "分项用能排名")
    CommonResult<List<EnergyUsageOverViewDTO>> getItemizationEnergyUsage(@RequestParam("energyType") Integer energyType);

    @GetMapping(value = PREFIX + "/time-energy")
    @Operation(summary = "时间-用水用电概况", description = "根据时间维度获取用能情况")
    CommonResult<List<EnergyUsageOverViewDTO>> getTimeEnergyUsage(@RequestParam("energyType") Integer energyType,
                                                                @RequestParam(value = "startTime", required = false)
                                                                @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
                                                                @RequestParam(value = "endTime", required = false)
                                                                @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime,
                                                                @RequestParam(value = "tenantId", required = false) Long tenantId,
                                                                @RequestParam("interval") String interval,
                                                                @RequestParam("dateformat") String dateformat,
                                                                @RequestParam(value = "locationId", required = false) String locationId);

    @GetMapping(value = PREFIX + "/time-energy-bim")
    @Operation(summary = "时间-用水用电概况-web端逻辑", description = "根据时间维度获取用能情况")
    CommonResult<LocationDeviceReportRespVO> getTimeEnergyUsageForBim(@RequestParam("energyType") Integer energyType,
                                                                      @RequestParam(value = "startTime", required = false)
                                                                  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
                                                                      @RequestParam(value = "endTime", required = false)
                                                                  @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime,
                                                                      @RequestParam(value = "tenantId", required = false) Long tenantId,
                                                                      @RequestParam("interval") String interval,
                                                                      @RequestParam("dateformat") String dateformat,
                                                                      @RequestParam(value = "locationId", required = false) String locationId,
                                                                      @RequestParam(value = "locationIdList", required = false) List<String> locationIdList);

    @GetMapping(value = PREFIX + "/count-locations-usage")
    @Operation(summary = "各区域-用水用电概况", description = "区域类型统计各楼栋的用电量")
    CommonResult<EnergyUsageCountDTO> countByLocationParentCode(@RequestParam("energyType") Integer energyType,
                                                                @RequestParam(value = "tenantId", required = false) Long tenantId);


    @GetMapping(value = PREFIX + "/count-location")
    @Operation(summary = "当前区域-用水用电概况", description = "区域类型统计当前楼栋的用电量")
    CommonResult<BigDecimal> countByLocation(@RequestParam(value = "deviceLocationCode",required = false) String deviceLocationCode,
                                             @RequestParam("energyType") Integer energyType,
                                             @RequestParam(value = "startTime", required = false)
                                             @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
                                             @RequestParam(value = "endTime", required = false)
                                             @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime);


    @GetMapping(PREFIX + "/metering-device-report")
    @Operation(summary = "实时抄表")
    CommonResult<List<EnergyRealTimeDTO>> meteringDeviceReport(@RequestParam("energyType") Integer energyType);

    @GetMapping(PREFIX + "/count-energy-scale")
    @Operation(summary = "能耗成本占比")
    CommonResult<EnergyTendencyDTO> countAnalysisByLocation(@RequestParam(value = "tenantId", required = false) Long tenantId,
                                                            @RequestParam("energyType") Integer energyType);

    @PostMapping(PREFIX + "/energy-overview-bim")
    @Operation(summary = "BIM->区域-用水用电总概况")
    CommonResult<List<LocationEnergyUsageRespVO>> getBuildingEnergyLocationForBim(@RequestBody LocationDeviceReportReqDTO reqDTO);

    @PostMapping(PREFIX + "/energy-usage-bim")
    @Operation(summary = "BIM->分项-用水用电总概况")
    CommonResult<List<LocationSubitemEnergyUsageRespVO>> getBuildingEnergyUsageForBim(@RequestBody LocationDeviceReportReqDTO reqDTO);
}
