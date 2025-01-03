package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.echarts.Echarts;
import com.sn.platform.framework.common.pojo.echarts.Series;
import com.sn.platform.framework.common.pojo.echarts.XAxis;
import com.sn.platform.framework.common.pojo.echarts.YAxis;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.*;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.energy.api.metering.dto.EnergyUsageOverViewDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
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
public class BimEnergyController {

    private final MeteringOverviewApi meteringOverviewApi;

    public BimEnergyController(MeteringOverviewApi meteringOverviewApi) {
        this.meteringOverviewApi = meteringOverviewApi;
    }

    @GetMapping("/energyLocationAnalysis/countRateByBuilding")
    @Operation(summary = "能耗排名", description = "能源类型获取房建、洞库下各区域的用电量，排名及其占比")
    @PermitAll
    public String countCarportStateList(@RequestParam("energyType") Integer energyType) {
        BimResultVO vo = new BimResultVO();
        List<EnergyRankingVO> result = Lists.newArrayList();
        // total
        List<EnergyUsageOverViewDTO> totalList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                null, null).getCheckedData();
        totalList.forEach(item -> {
            EnergyRankingVO energyRankingVO = new EnergyRankingVO();
            energyRankingVO.setName(item.getName());
            energyRankingVO.setTotal(item.getUsage());
            result.add(energyRankingVO);
        });
        // currentYear
        LocalDateTime[] thisYear = LocalDateTimeUtils.thisYear();
        List<EnergyUsageOverViewDTO> currentYearList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                thisYear[0], thisYear[1]).getCheckedData();
        result.forEach(item -> currentYearList.forEach(li -> {
            if(item.getName().equals(li.getName())){
                item.setCurrentMonth(li.getUsage());
            }
        }));
        // lastYear
        LocalDateTime[] lastYear = LocalDateTimeUtils.lastYear();
        List<EnergyUsageOverViewDTO> lastYearList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                lastYear[0], lastYear[1]).getCheckedData();
        result.forEach(item -> lastYearList.forEach(li -> {
            if(item.getName().equals(li.getName())){
                item.setLastYear(li.getUsage());
            }
        }));
        // thisMonth
        LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
        List<EnergyUsageOverViewDTO> thisMonthList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                thisMonth[0],thisMonth[1]).getCheckedData();
        result.forEach(item -> thisMonthList.forEach(li -> {
            if(item.getName().equals(li.getName())){
                item.setCurrentMonth(li.getUsage());
            }
        }));
        // lastMonth
        LocalDateTime[] lastMonth = LocalDateTimeUtils.lastMonth();
        List<EnergyUsageOverViewDTO> lastMonthList = meteringOverviewApi.getBuildingEnergyUsage(energyType,
                lastMonth[0],lastMonth[1]).getCheckedData();
        result.forEach(item -> lastMonthList.forEach(li -> {
            if(item.getName().equals(li.getName())){
                item.setLastMonth(li.getUsage());
            }
        }));
        vo.setCode("200");
        vo.setMsg(result);
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countLocationByDay")
    @Operation(summary = "本月能源用量", description = "根据时间，能源类型和区域类型统计本月每天能源用量")
    @PermitAll
    public String countLocationByDay(@RequestParam("deviceLocationCode") String deviceLocationCode,
                                     @RequestParam("energyType") Integer energyType) {
        // 只查询本月
        LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
        Long tenantId = null;
        if(StrUtil.isNotBlank(deviceLocationCode)){
            tenantId = ChPlatformTenantEnum.findByCode(deviceLocationCode);
        }
        List<EnergyUsageOverViewDTO> result = meteringOverviewApi.getTimeEnergyUsage(energyType,
                thisMonth[0],thisMonth[1], tenantId).getCheckedData();

        List<Map<String, Object>> list = Lists.newArrayList();
        result.forEach(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("total", item.getUsage());
            map.put("data", item.getName());
            list.add(map);
        });
        Map<String,Object> param = new HashMap<>();
        param.put("startTime", LocalDateTimeUtil.formatNormal(thisMonth[0]));
        param.put("endTime", LocalDateTimeUtil.formatNormal(thisMonth[1]));
        return JSONUtil.toJsonStr(EchartsUtils.createDay(param, list));
    }

    @GetMapping("/energyLocationAnalysis/countByLocationParentCode")
    @Operation(summary = "各楼栋用水量", description = "根据能源类型和区域类型统计各楼栋的用水量")
    @PermitAll
    public String countByLocationParentCode(BaseCountReqVO reqVO) {
        // TODO 待开发
        Echarts echarts = new Echarts();
        XAxis xAxis = new XAxis();
        List<String> xAxisList = Lists.newArrayList();
        xAxis.setType("category");
        List<BigDecimal> data = Lists.newArrayList();
        List<Series> seriesList = Lists.newArrayList();
        Series series = new Series();
        series.setType("bar");

        xAxisList.add("一楼");
        xAxisList.add("二楼");
        xAxisList.add("三楼");
        xAxisList.add("四楼");
        xAxisList.add("五楼");
        xAxisList.add("六楼");
        xAxisList.add("七楼");
        xAxisList.add("八楼");
        xAxisList.add("九楼");
        xAxisList.add("十楼");
        xAxisList.add("十一楼");
        data.add(BigDecimal.valueOf(9));
        data.add(BigDecimal.valueOf(7));
        data.add(BigDecimal.valueOf(7));
        data.add(BigDecimal.valueOf(2));
        data.add(BigDecimal.valueOf(1));
        data.add(BigDecimal.valueOf(1));
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);
        data.add(BigDecimal.ZERO);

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

    @GetMapping("/energyLocationAnalysis/countAnalysisByLocation")
    @Operation(summary = "能耗趋势同比", description = "根据区域编号统计能耗总数，成本，同比")
    @PermitAll
    public String countAnalysisByLocation(BaseCountReqVO reqVO) {
        // TODO 待开发
        EnergyTendencyVO vo = new EnergyTendencyVO();
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countByLocation")
    @Operation(summary = "根据区域编号统计能耗总数", description = "根据区域编号和能耗类型统计电或水的能耗总数")
    @PermitAll
    public String countByLocation(BaseCountReqVO reqVO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        vo.setMsg("3710.00");
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countMonthByLocation")
    @Operation(summary = "根据区域编号统计本月能耗总数", description = "根据区域编号和能耗类型统计本月电或水的能耗总数")
    @PermitAll
    public String countMonthByLocation(BaseCountReqVO reqVO) {
        // TODO 待开发
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        //当前区域下的能耗值
        vo.setMsg("3710.00");
        return JSONUtil.toJsonStr(vo);
    }

    @GetMapping("/energyLocationAnalysis/countLocationByHour")
    @Operation(summary = "用水用电一日能耗", description = "根据时间和能源类型统计一天的用水用电量")
    @PermitAll
    public String countLocationByHour(BaseCountReqVO reqVO) {
        // TODO 待开发
        List<Map<String, Object>> list = Lists.newArrayList();
        Map<String, Object> map = new HashMap<>();
        map.put("total", 1096.0);
        map.put("data", 7);
        list.add(map);

        Map<String, Object> map1 = new HashMap<>();
        map1.put("total", 1516.0);
        map1.put("data", 8);
        list.add(map1);

        Map<String, Object> map2 = new HashMap<>();
        map2.put("total", 4085.0);
        map2.put("data", 9);
        list.add(map2);
        return JSONUtil.toJsonStr(EchartsUtils.createHour(list));
    }

    @GetMapping("/energyLocationAnalysis/findMixEnergyList")
    @Operation(summary = "水表/电表实时能耗数据", description = "获取所有区域的水电表数据信息")
    @PermitAll
    public String findMixEnergyList(BaseCountReqVO reqVO) {
        // TODO 待开发，需要返回水电表的实时数据
        BimResultVO vo = new BimResultVO();
        vo.setCode("200");
        List<EnergyRealTimeVO> list = Lists.newArrayList();
        vo.setMsg(list);
        return JSONUtil.toJsonStr(vo);
    }

}
