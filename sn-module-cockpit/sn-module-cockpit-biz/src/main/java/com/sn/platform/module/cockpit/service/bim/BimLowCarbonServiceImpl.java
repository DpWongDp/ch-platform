package com.sn.platform.module.cockpit.service.bim;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EnergyTrendDataRespVO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EnergyTrendRespVO;
import com.sn.platform.module.cockpit.enums.EnergyOverviewTypeConstants;
import com.sn.platform.module.energy.api.metering.MeteringOverviewApi;
import com.sn.platform.module.energy.api.metering.dto.*;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

/**
 * @author LLD
 * @date 2024/1/12
 */
@Service
public class BimLowCarbonServiceImpl implements BimLowCarbonService{

    @Resource
    private MeteringOverviewApi meteringOverviewApi;

    @Override
    public MeteringEnergyOverviewRespDTO getEnergyOverview() {
        List<Integer> type = new ArrayList<>();
        type.add(DataTypeConstants.ELECTRICITY_METER);
        type.add(DataTypeConstants.WATER_METERS);
        type.add(DataTypeConstants.THE_GAS_METER);
        return meteringOverviewApi.getEnergyOverview(type).getCheckedData();
    }

    @Override
    public MeteringCarbonTrendRespDTO getCarbonTrend() {
        return meteringOverviewApi.getCarbonOverview().getCheckedData();
    }

    @Override
    public EnergyTrendRespVO getEnergyTrend() {
        EnergyTrendRespVO respVO = new EnergyTrendRespVO();
        EnergyTrendDataRespVO data = new EnergyTrendDataRespVO();
        Map<String, List<BigDecimal>> y = new HashMap<>();
        List<MeteringOverviewAnalysisRespDTO> list;
        list = meteringOverviewApi.meteringOverviewAnalysis(new MeteringOverviewReqDTO()
                .setDateType("year").setList(Arrays.asList(1,2,3))).getCheckedData();
        if (list.size() > 0) {
            for (MeteringOverviewAnalysisRespDTO dto: list){
                List<BigDecimal> yData = new ArrayList<>();
                List<String> x = new ArrayList<>();
                for (MeteringDeviceRespDTO res : dto.getList()) {
                    String xTitle = res.getDimension().substring(2).replace("-0", "-");
                    x.add(xTitle);
                    yData.add(res.getValue());
                }
                y.put(Objects.requireNonNull(EnergyOverviewTypeConstants.of(dto.getType())).getTitle(), yData);
                data.setXData(x);
            }
        }
        data.setData(y);
        respVO.setData(data);
        return respVO;
    }

    @Override
    public MeteringCommonRankResDTO getElectProportion() {
        return meteringOverviewApi.getRankByType(EnergyOverviewTypeConstants.ELECT.getType()).getCheckedData();
    }

    @Override
    public MeteringCommonRankResDTO getWaterProportion() {
        return meteringOverviewApi.getRankByType(EnergyOverviewTypeConstants.WATER.getType()).getCheckedData();
    }

    @Override
    public MeteringCommonRankResDTO getGasRank() {
        return meteringOverviewApi.getRankByType(EnergyOverviewTypeConstants.GAS.getType()).getCheckedData();
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisMonthEnergyOverview() {
        String beginTime =  DateUtil.beginOfMonth(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String endTime = DateUtil.endOfMonth(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        CommonResult<List<MeteringEnergyOverviewDataRespDTO>> thisMonth =  meteringOverviewApi.getThisMonthEnergyOverview(beginTime, endTime);
        return thisMonth;
    }

    @Override
    public List<MeteringEnergyOverviewDataRespDTO> getThisYearEnergyReduction() {
        String beginTime =  DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String endTime = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        CommonResult<List<MeteringEnergyOverviewDataRespDTO>> thisMonth =  meteringOverviewApi.getThisYearEnergyReduction(beginTime, endTime);
        return thisMonth.getCheckedData();
    }

    @Override
    public MeteringCommonProportionDataRespDTO getGreenEnergyOverview() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        String beginTime =  DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String endTime = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getGreenEnergyOverview(beginTime, endTime);
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        // xData
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespDTO getGreenEnergyReductioUse() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        String beginTime =  DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String endTime = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getGreenEnergyReductioUse(beginTime, endTime);
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        // xData
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespDTO getThisYearEnergySaveTrend() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        // xData
        String beginTime =  DateUtil.beginOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String endTime = DateUtil.endOfYear(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getThisYearEnergySaveTrend(beginTime, endTime);
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespDTO getEnergyTrendByType(Integer type) {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        List<String> xData = new ArrayList<>();
        // xData
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getEnergyTrendByType(type);
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        xData = checkedData.getXData();
        Map<String, List<BigDecimal>> chartdata = new HashMap<>(2);
        chartdata.put("Data 1", CollUtil.newLinkedList());
        result.setChartdata(chartdata);
        result.setXData(xData);
        return result;
    }

    @Override
    public List<Map<String,Object>> getEnergyTopByType(Integer type) {
        List<Map<String,Object>> result = new ArrayList<>();
        CommonResult<List<Map<String,Object>>> apiData = meteringOverviewApi.getEnergyTopByType(type);
        result = apiData.getCheckedData();
        return result;
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getTodayPhotovoltaics() {
        String beginTime =  DateUtil.beginOfDay(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        String endTime = DateUtil.endOfDay(new Date()).toString("yyyy-MM-dd HH:mm:ss");
        CommonResult<List<MeteringEnergyOverviewDataRespDTO>> thisMonth =  meteringOverviewApi.getTodayPhotovoltaics(beginTime, endTime);
        return thisMonth;
    }

    @Override
    public MeteringCommonProportionDataRespDTO getPowerGenerationAnalysis() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        // xData
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getPowerGenerationAnalysis();
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespDTO getPowerGenerationDuration() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        // xData
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getPowerGenerationDuration();
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }

    @Override
    public CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getEnvironmentalMonitoring() {
        return meteringOverviewApi.getEnvironmentalMonitoring();
    }

    @Override
    public MeteringCommonProportionDataRespDTO getElectricityAnalysis() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getElectricityAnalysis();
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }

    @Override
    public MeteringCommonProportionDataRespDTO getBenefitAnalysis() {
        MeteringCommonProportionDataRespDTO result = new MeteringCommonProportionDataRespDTO();
        // xData
        CommonResult<MeteringCommonProportionDataRespDTO> apiData = meteringOverviewApi.getBenefitAnalysis();
        MeteringCommonProportionDataRespDTO checkedData = apiData.getCheckedData();
        result.setChartdata(checkedData.getChartdata());
        result.setXData(checkedData.getXData());
        return result;
    }
}
