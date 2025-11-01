package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.enums.DateIntervalEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.convert.ChartDataConverter;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.cockpit.enums.TenantMeanEnum;
import com.sn.platform.module.cockpit.service.energy.EnergyDataService;
import com.sn.platform.module.cockpit.vo.EChartsVO;
import com.sn.platform.module.energy.api.metering.EnergyCockpitApi;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.energy.api.metering.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    private final EnergyCockpitApi energyCockpitApi;

    @Autowired
    private EnergyDataService energyDataService;

    public BimEnergyController(MeteringOverviewApi meteringOverviewApi, EnergyCockpitApi energyCockpitApi) {
        this.meteringOverviewApi = meteringOverviewApi;
        this.energyCockpitApi = energyCockpitApi;
    }

    @GetMapping("/energyLocationAnalysis/countRateByBuilding")
    @Operation(summary = "能耗排名", description = "能源类型获取房建、洞库下各区域的用电量，排名及其占比")
    @PermitAll
    public String countRateByBuilding(@RequestParam("energyType") Integer energyType,
                                        @RequestParam(value = "interval") String interval) {
        Long tenantId = TenantContextHolder.getTenantId();
        // 通过Service调用缓存方法
        return energyDataService.getCachedEnergyRankingData(energyType, interval, tenantId);
    }

    @GetMapping("/energyLocationAnalysis/countLocationByDay")
    @Operation(summary = "本年/月/日能源用量", description = "根据时间统计维度，能源类型和区域类型统计能源用量")
    @PermitAll
    public String countLocationByDay(@RequestParam(value = "deviceLocationCode", required = false) String deviceLocationCode,
                                     @RequestParam("energyType") Integer energyType,
                                     @RequestParam("interval") Integer interval,
                                     @RequestParam(value = "locationId", required = false) String locationId) {

        Long tenantId = TenantContextHolder.getTenantId();

        long startTime = System.currentTimeMillis();
        // 0.若是房建/洞库直接查询
        if (ChPlatformTenantEnum.F.getCode().equals(deviceLocationCode) ||ChPlatformTenantEnum.D.getCode().equals(deviceLocationCode) ) {
            String histogram = "";
            if (DateIntervalEnum.HOUR.getInterval().equals(interval)) {
                histogram = "day";
            } else if (DateIntervalEnum.DAY.getInterval().equals(interval)) {
                histogram = "month";
            } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
                histogram = "year";
            }
            CommonResult<List<HomeEnergyStatisticsRespDTO>> listCommonResult = energyCockpitApi.statisticsValue(energyType, histogram);
            List<HomeEnergyStatisticsRespDTO> dataList = listCommonResult.getCheckedData();
            // 自动识别时间粒度并转换
            EChartsVO result = ChartDataConverter.convertToECharts(dataList);
            return JSONUtil.toJsonStr(result);
        }

        String result = energyDataService.getCachedEnergyData(deviceLocationCode, energyType, interval, locationId, tenantId);
        long endTime = System.currentTimeMillis();

        log.info("优化版接口执行完成，总耗时: {}ms", endTime - startTime);
        return result;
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
        Long tenantId = TenantContextHolder.getTenantId();
        // 通过Service调用缓存方法
        return energyDataService.getCachedEnergyItemizationData(energyType, tenantId);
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
