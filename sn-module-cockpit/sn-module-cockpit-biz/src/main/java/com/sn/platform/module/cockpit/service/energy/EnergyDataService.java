package com.sn.platform.module.cockpit.service.energy;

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
import com.sn.platform.module.cockpit.controller.admin.bim.utils.CollectionUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.EchartsUtils;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.BimResultVO;
import com.sn.platform.module.cockpit.enums.ChPlatformTenantEnum;
import com.sn.platform.module.energy.api.metering.MeteringApi;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.energy.api.metering.dto.EnergyLocationDTO;
import com.sn.platform.module.energy.api.metering.dto.LocationDeviceReportReqDTO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportDataRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationDeviceReportRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationEnergyUsageRespVO;
import com.sn.platform.module.energy.api.metering.vo.LocationSubitemEnergyUsageRespVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class EnergyDataService {

    @Autowired
    private MeteringApi meteringApi;

    @Autowired
    private MeteringOverviewApi meteringOverviewApi;

    @Autowired
    private CacheManager cacheManager;

    // 使用专门的缓存名 "energyData"，该缓存配置为30秒过期
    // 关键修改：添加 cacheManager = "energyCacheManager"
    @Cacheable(value = "energyData",
            cacheManager = "energyCacheManager",  // ← 这是关键！
            key = "#deviceLocationCode + '_' + #energyType + '_' + #interval + '_' " +
                    "+ #locationId + '_' + #tenantId + '_' + T(java.time.LocalDate).now().toString()")
    public String getCachedEnergyData(String deviceLocationCode, Integer energyType, Integer interval, String locationId, Long tenantId) {
        log.info("执行能源数据查询业务逻辑...");

        // 你的业务逻辑...
        LocalDateTime[] date;
        String dateFormat;
        String esInterval;

        if (ObjectUtil.isNull(interval)){
            return null;
        }else if (DateIntervalEnum.HOUR.getInterval().equals(interval)){
            date = LocalDateTimeUtils.today();
            dateFormat = "HH";
            esInterval = "1h";
        }else if (DateIntervalEnum.DAY.getInterval().equals(interval)){
            date = LocalDateTimeUtils.thisMonth();
            dateFormat = "dd";
            esInterval = "1d";
        } else if (DateIntervalEnum.MONTH.getInterval().equals(interval)) {
            date = LocalDateTimeUtils.thisYear();
            dateFormat = "MM";
            esInterval = "1M";
        }else {
            return null;
        }

        List<String> locationIdList = null;
        if(StrUtil.isNotBlank(deviceLocationCode)){
            tenantId = ChPlatformTenantEnum.findByCode(deviceLocationCode);
            List<EnergyLocationDTO> locationDTOList = meteringApi.levelConfig().getCheckedData();
            locationIdList = locationDTOList.stream().map(EnergyLocationDTO::getLocationId).toList();
        }

        LocationDeviceReportRespVO respVO = meteringOverviewApi.getTimeEnergyUsageForBim(energyType,
                date[0], date[1], tenantId, esInterval, dateFormat, locationId, locationIdList).getCheckedData();

        List<LocationDeviceReportDataRespVO> resultList = respVO.getList();
        List<Map<String, Object>> mapList = CollectionUtils.convertToMapList(resultList, dateFormat);
        String result = JSONUtil.toJsonStr(EchartsUtils.createEchartsRespData(mapList));

        log.info("能源数据查询完成，结果长度: {}", result.length());
        return result;
    }

    /**
     * 缓存能耗排名数据 - 统一30秒缓存
     * @param energyType 能源类型
     * @param interval 时间间隔（DAY/MONTH/YEAR）
     * @param tenantId 租户ID
     * @return 排名数据JSON字符串
     */
    @Cacheable(value = "energyRanking",
            cacheManager = "energyCacheManager",
            key = "#energyType + '_' + #interval + '_' + #tenantId + '_' + T(java.time.LocalDate).now().toString()")
    public String getCachedEnergyRankingData(Integer energyType, String interval, Long tenantId) {
        log.info("执行能耗排名数据查询业务逻辑 - energyType: {}, interval: {}, tenantId: {}",
                energyType, interval, tenantId);

        return executeRankingBusinessLogic(energyType, interval);
    }

    /**
     * 执行排名业务逻辑
     */
    private String executeRankingBusinessLogic(Integer energyType, String interval) {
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
                log.info("查询日级能耗排名数据：{} - {}", today[0], today[1]);
                energyUsageRespVOList = meteringOverviewApi.getBuildingEnergyLocationForBim(reqDTO).getCheckedData();
                break;
            case MONTH:  // 月级统计
                LocalDateTime[] thisMonth = LocalDateTimeUtils.thisMonth();
                reqDTO.setStartTime(thisMonth[0]);
                reqDTO.setEndTime(thisMonth[1]);
                log.info("查询月级能耗排名数据：{} - {}", thisMonth[0], thisMonth[1]);
                energyUsageRespVOList = meteringOverviewApi.getBuildingEnergyLocationForBim(reqDTO).getCheckedData();
                break;
            case YEAR:   // 年级统计
                LocalDateTime[] thisYear = LocalDateTimeUtils.thisYear();
                reqDTO.setStartTime(thisYear[0]);
                reqDTO.setEndTime(thisYear[1]);
                log.info("查询年级能耗排名数据：{} - {}", thisYear[0], thisYear[1]);
                energyUsageRespVOList = meteringOverviewApi.getBuildingEnergyLocationForBim(reqDTO).getCheckedData();
                break;
        }

        vo.setCode("200");
        vo.setMsg(energyUsageRespVOList);
        String result = JSONUtil.toJsonStr(vo);

        log.info("能耗排名数据查询完成，结果长度: {}", result.length());
        return result;
    }

    /**
     * 缓存分项能耗用量数据 - 30秒缓存
     * @param energyType 能源类型
     * @param tenantId 租户ID
     * @return 分项能耗数据JSON字符串
     */
    @Cacheable(value = "energyItemization",
            cacheManager = "energyCacheManager",
            key = "#energyType + '_' + #tenantId + '_' + T(java.time.LocalDate).now().toString()")
    public String getCachedEnergyItemizationData(Integer energyType, Long tenantId) {
        log.info("执行分项能耗用量数据查询业务逻辑 - energyType: {}, tenantId: {}", energyType, tenantId);

        return executeItemizationBusinessLogic(energyType);
    }

    /**
     * 执行分项能耗业务逻辑
     */
    private String executeItemizationBusinessLogic(Integer energyType) {
        Echarts echarts = new Echarts();
        XAxis xAxis = new XAxis();
        xAxis.setType("category");
        List<Series> seriesList = Lists.newArrayList();
        Series series = new Series();
        series.setType("bar");

        log.info("开始查询分项能耗配置数据...");
        List<EnergyLocationDTO> energyLocationDTOList = meteringApi.usageConfig().getCheckedData();
        List<String> idList = energyLocationDTOList.stream().map(EnergyLocationDTO::getLocationId).toList();
        List<String> nameList = energyLocationDTOList.stream().map(EnergyLocationDTO::getLocationName).toList();
        log.info("获取到{}个分项配置", energyLocationDTOList.size());

        LocationDeviceReportReqDTO reqDTO = new LocationDeviceReportReqDTO();
        reqDTO.setType(energyType);
        reqDTO.setLocationIdList(idList);
        reqDTO.setLocationNameList(nameList);

        log.info("开始查询分项能耗使用数据...");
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

        // 设置Y轴
        YAxis yAxis = new YAxis();
        yAxis.setType("value");

        // 赋值
        echarts.setyAxis(yAxis);
        echarts.setxAxis(xAxis);
        echarts.setSeries(seriesList);

        String result = JSONUtil.toJsonStr(echarts);
        log.info("分项能耗用量数据查询完成，结果长度: {}", result.length());
        return result;
    }
}
