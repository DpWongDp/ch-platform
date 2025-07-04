package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.CollectionUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EnergyRankingVO;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.cockpit.enums.TenantMeanEnum;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.energy.api.metering.dto.*;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportDataRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationEnergyUsageRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationSubitemEnergyUsageRespVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author LLD
 * @date 2024/12/4
 */
@Tag(name = "BIM驾驶舱-能源能耗分析")
@RequestMapping("/cockpit/bim")
@RestController
@Validated
@Slf4j
public class BimEnergyController {

    private final MeteringOverviewApi meteringOverviewApi;

    private final MeteringApi meteringApi;

    public BimEnergyController(MeteringOverviewApi meteringOverviewApi, MeteringApi meteringApi) {
        this.meteringOverviewApi = meteringOverviewApi;
        this.meteringApi = meteringApi;
    }

    @GetMapping("/energyLocationAnalysis/countRateByBuilding")
    @Operation(summary = "能耗排名", description = "能源类型获取房建、洞库下各区域的用电量，排名及其占比")
    @PermitAll
    public String countRateByBuilding(@RequestParam("energyType") Integer energyType,
                                        @RequestParam(value = "interval") String interval) {
        BimResultVO vo = new BimResultVO();
        List<EnergyLocationDTO> locationDTOList = meteringApi.levelConfig().getCheckedData();
        List<String> locationIdList = locationDTOList.stream().map(EnergyLocationDTO::getLocationId).toList();
        List<String> locationNameList = locationDTOList.stream().map(EnergyLocationDTO::getLocationName).toList();
        DateIntervalEnum intervalEnum = DateIntervalEnum.valueOf(Integer.parseInt(interval));
        List<LocationEnergyUsageRespVO> energyUsageRespVOList = new ArrayList<>();

        LocationDeviceReportReqDTO reqDTO = new LocationDeviceReportReqDTO();
        reqDTO.setLocationIdList(locationIdList);
        reqDTO.setLocationNameList(locationNameList);
        reqDTO.setType(energyType);

        switch (intervalEnum) {
            case DAY:    // 天级统计
                LocalDateTime[] today = LocalDateTimeUtils.today();
                reqDTO.setStartTime(today[0]);
                reqDTO.setEndTime(today[1]);
                energyUsageRespVOList = meteringOverviewApi.getBuildingEnergyLocationForBim(reqDTO).getCheckedData();
                break;
            case MONTH:  // 月级统计
                LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
                reqDTO.setStartTime(thisMonth[0]);
                reqDTO.setEndTime(thisMonth[1]);
                energyUsageRespVOList = meteringOverviewApi.getBuildingEnergyLocationForBim(reqDTO).getCheckedData();
                break;
            case YEAR:   // 年级统计
                LocalDateTime[] thisYear = LocalDateTimeUtils.thisYear();
                reqDTO.setStartTime(thisYear[0]);
                reqDTO.setEndTime(thisYear[1]);
                energyUsageRespVOList = meteringOverviewApi.getBuildingEnergyLocationForBim(reqDTO).getCheckedData();
                break;
        }

        vo.setCode("200");
        vo.setMsg(energyUsageRespVOList);
        return JSONUtil.toJsonStr(vo);

      /*  switch (intervalEnum) {
            case DAY:    // 天级统计
                LocalDateTime[] today = LocalDateTimeUtils.today();
                List<EnergyUsageOverViewDTO> todayList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                        today[0],today[1]).getCheckedData();
                todayList.forEach(item -> {
                    EnergyRankingVO energyRankingVO = new EnergyRankingVO();
                    energyRankingVO.setName(item.getName());
                    energyRankingVO.setTotal(item.getUsage());
                    result.add(energyRankingVO);
                });
                break;
            case MONTH:  // 月级统计
                LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
                List<EnergyUsageOverViewDTO> thisMonthList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                        thisMonth[0],thisMonth[1]).getCheckedData();
                thisMonthList.forEach(item -> {
                    EnergyRankingVO energyRankingVO = new EnergyRankingVO();
                    energyRankingVO.setName(item.getName());
                    energyRankingVO.setTotal(item.getUsage());
                    result.add(energyRankingVO);
                });
                break;
            case YEAR:   // 年级统计
                LocalDateTime[] thisYear = LocalDateTimeUtils.thisYear();
                List<EnergyUsageOverViewDTO> currentYearList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                        thisYear[0], thisYear[1]).getCheckedData();
                currentYearList.forEach(item -> {
                    EnergyRankingVO energyRankingVO = new EnergyRankingVO();
                    energyRankingVO.setName(item.getName());
                    energyRankingVO.setTotal(item.getUsage());
                    result.add(energyRankingVO);
                });
                break;
        }

        // 根据总用量倒序
        result.sort((a, b) -> b.getTotal().compareTo(a.getTotal()));

        vo.setCode("200");
        vo.setMsg(result);
        return JSONUtil.toJsonStr(vo);*/
    }

    @GetMapping("/energyLocationAnalysis/countLocationByDay")
    @Operation(summary = "本年/月/日能源用量", description = "根据时间统计维度，能源类型和区域类型统计能源用量")
    @PermitAll
    public String countLocationByDay(@RequestParam(value = "deviceLocationCode", required = false) String deviceLocationCode,
                                     @RequestParam("energyType") Integer energyType,
                                     @RequestParam("interval") Integer interval,
                                     @RequestParam(value = "locationId", required = false) String locationId) {
        LocalDateTime[] date;
        String dateFormat;
        String esInterval;
        if (ObjectUtil.isNull(interval)){
            return null;
        }else if (DateIntervalEnum.HOUR.getInterval().equals(interval)){
            //本日，按小时划分
            date = LocalDateTimeUtils.today();
            dateFormat = "HH";
            esInterval = "1h";
        }else if (DateIntervalEnum.DAY.getInterval().equals(interval)){
            //本月，按天划分
            date = LocalDateTimeUtils.thisMonth();
            dateFormat = "dd";
            esInterval = "1d";
        } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            //本年，按月划分
            date = LocalDateTimeUtils.thisYear();
            dateFormat = "MM";
            esInterval = "1M";
        }else {
            return null;
        }

        Long tenantId = null;
        List<String> locationIdList = null;
        if(StrUtil.isNotBlank(deviceLocationCode)){
            tenantId = ChPlatformTenantEnum.findByCode(deviceLocationCode);
            List<EnergyLocationDTO> locationDTOList = meteringApi.levelConfig().getCheckedData();
            locationIdList = locationDTOList.stream().map(EnergyLocationDTO::getLocationId).toList();
        }

        LocationDeviceReportRespVO respVO = meteringOverviewApi.getTimeEnergyUsageForBim(energyType,
                date[0], date[1], tenantId, esInterval, dateFormat, locationId, locationIdList).getCheckedData();

        List<LocationDeviceReportDataRespVO> resultList = respVO.getList();
        // 传递dateFormat参数
        List<Map<String, Object>> mapList = CollectionUtils.convertToMapList(resultList, dateFormat);

        return JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(mapList));
    }

    @GetMapping("/energyLocationAnalysis/countByLocationParentCode")
    @Operation(summary = "各楼栋能耗用量", description = "根据能源类型和区域类型统计各楼栋的能源用量")
    @PermitAll
    public String countByLocationParentCode(@RequestParam(value = "deviceLocationCode", required = false) String deviceLocationCode,
                                            @RequestParam("energyType") Integer energyType) {
        Long tenantId = null;
        if(StrUtil.isNotBlank(deviceLocationCode)){
            tenantId = ChPlatformTenantEnum.findByCode(deviceLocationCode);
        }
        Echarts echarts = new Echarts();
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        List<Series> seriesList = Lists.newArrayList();
        Series series = new Series();
        series.setType("bar");

        EnergyUsageCountDTO countDTO = meteringOverviewApi.countByLocationParentCode(energyType,tenantId)
                .getCheckedData();
        List<BigDecimal> data = countDTO.getData();
        List<String> xAxisList = countDTO.getXAxisList();

        xAxis.setData(xAxisList);
        series.setData(data);
        seriesList.add(series);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(seriesList);
        return JSONUtil.toJsonStr(echarts);
    }

    @GetMapping("/energyLocationAnalysis/countByItemization")
    @Operation(summary = "分项能耗用量", description = "根据能源类型和区域类型统计各分项的能源用量")
    @PermitAll
    public String countByItemization(@RequestParam("energyType") Integer energyType) {
        Echarts echarts = new Echarts();
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        List<Series> seriesList = Lists.newArrayList();
        Series series = new Series();
        series.setType("bar");

        List<EnergyLocationDTO> energyLocationDTOList = meteringApi.usageConfig().getCheckedData();
        List<String> idList = energyLocationDTOList.stream().map(EnergyLocationDTO::getLocationId).toList();
        List<String> nameList = energyLocationDTOList.stream().map(EnergyLocationDTO::getLocationName).toList();

        LocationDeviceReportReqDTO reqDTO = new LocationDeviceReportReqDTO();
        reqDTO.setType(energyType);
        reqDTO.setLocationIdList(idList);
        reqDTO.setLocationNameList(nameList);
        List<LocationSubitemEnergyUsageRespVO> respVOList = meteringOverviewApi.getBuildingEnergyUsageForBim(reqDTO).getCheckedData();
        List<String> xAxisList = respVOList.stream().map(LocationSubitemEnergyUsageRespVO::getLocationName).toList();
        xAxis.setData(xAxisList);
        ArrayList<BigDecimal> seriesData = new ArrayList<>();
        respVOList.forEach(subItemEnergyUsage -> {
            BigDecimal currentMonthTotal = subItemEnergyUsage.getBannerRespVO().getCurrentMonthTotal();
            seriesData.add(currentMonthTotal);
        });
        series.setData(seriesData);
        seriesList.add(series);
        // 赋值
        echarts.setxAxis(xAxis);
        echarts.setSeries(seriesList);
        return JSONUtil.toJsonStr(echarts);
       /* List<EnergyUsageOverViewDTO> countDTO = meteringOverviewApi.getItemizationEnergyUsage(energyType)
                .getCheckedData();
        List<String> xAxisList = countDTO.stream().map(EnergyUsageOverViewDTO::getName).toList();
        List<BigDecimal> data = countDTO.stream().map(EnergyUsageOverViewDTO::getUsage).toList();

        xAxis.setData(xAxisList);
        series.setData(data);
        seriesList.add(series);
        YAxis yAxis = new YAxis();
        yAxis.setType("value");
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(seriesList);
        return JSONUtil.toJsonStr(echarts);*/
    }

    @GetMapping("/energyLocationAnalysis/countAnalysisByLocation")
    @Operation(summary = "能耗趋势同比", description = "根据区域编号统计能耗总数，成本，同比")
    @PermitAll
    public String countAnalysisByLocation(@RequestParam(value = "deviceLocationCode",required = false) String deviceLocationCode,
                                          @RequestParam("energyType") Integer energyType) {
        Long tenantId = null;
        if(StrUtil.isNotBlank(deviceLocationCode)){
            tenantId = ChPlatformTenantEnum.findByCode(deviceLocationCode);
        }
        EnergyTendencyDTO vo = meteringOverviewApi.countAnalysisByLocation(tenantId, energyType).getCheckedData();
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countByLocation")
    @Operation(summary = "根据区域编号统计能耗总数", description = "根据区域编号和能耗类型统计电或水的能耗总数")
    @PermitAll
    public String countByLocation(@RequestParam(value = "deviceLocationCode",required = false) String deviceLocationCode,
                                  @RequestParam("energyType") Integer energyType) {
        BigDecimal usage = meteringOverviewApi.countByLocation(deviceLocationCode, energyType,null,null)
                .getCheckedData();
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        vo.setMsg(String.valueOf(usage));
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countMonthByLocation")
    @Operation(summary = "根据区域编号统计本月能耗总数", description = "根据区域编号和能耗类型统计本月电或水的能耗总数")
    @PermitAll
    public String countMonthByLocation(@RequestParam(value = "deviceLocationCode",required = false) String deviceLocationCode,
                                       @RequestParam("energyType") Integer energyType) {
        LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
        BigDecimal usage = meteringOverviewApi.countByLocation(deviceLocationCode, energyType,thisMonth[0],thisMonth[1])
                .getCheckedData();
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        //当前区域下的能耗值
        vo.setMsg(String.valueOf(usage));
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countLocationByHour")
    @Operation(summary = "用水用电一日能耗", description = "根据时间和能源类型统计一天的用水用电量")
    @PermitAll
    public String countLocationByHour(@RequestParam(value = "deviceLocationCode", required = false) String deviceLocationCode,
                                      @RequestParam("energyType") Integer energyType) {

        // 只查询本月
        LocalDateTime[] today = LocalDateTimeUtils.today();
        Long tenantId = null;
        if(StrUtil.isNotBlank(deviceLocationCode)){
            tenantId = ChPlatformTenantEnum.findByCode(deviceLocationCode);
        }
        List<EnergyUsageOverViewDTO> result = meteringOverviewApi.getTimeEnergyUsage(energyType,
                today[0],today[1], tenantId, "1h", "HH", null).getCheckedData();

        List<Map<String, Object>> list = Lists.newArrayList();
        result.forEach(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("total", item.getUsage());
            map.put("data", item.getName());
            list.add(map);
        });
        return JSONUtil.toJsonStr(EchartsUtils.createHour(list));
    }

    @GetMapping("/energyLocationAnalysis/findMixEnergyList")
    @Operation(summary = "水表/电表实时能耗数据", description = "获取所有区域的水电表数据信息")
    @PermitAll
    public String findMixEnergyList(@RequestParam("energyType") Integer energyType) {
        Long tenantId = ChPlatformTenantEnum.F.getTenantId();
        TenantContextHolder.setTenantId(tenantId);
        TenantContextHolder.setIgnore(false);
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        List<EnergyRealTimeDTO> realTimeDTOS = meteringOverviewApi.meteringDeviceReport(energyType).getCheckedData();
        // 转义区域名称
        realTimeDTOS.forEach(item ->
                item.setParentLocationName(TenantMeanEnum.getTenantNameByTenantId(item.getParentLocationName()))
        );
        vo.setMsg(realTimeDTOS);
        return JSONUtil.toJsonStr(vo);
    }

}
