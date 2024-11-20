package com.sn.platform.module.cockpit.service.bim;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.EnergyTrendRespVO;
import com.sn.platform.module.energy.api.metering.dto.*;

import java.util.List;
import java.util.Map;

/**
 * @author LLD
 * @date 2024/1/12
 */
public interface BimLowCarbonService {

    MeteringEnergyOverviewRespDTO getEnergyOverview();

    MeteringCarbonTrendRespDTO getCarbonTrend();

    EnergyTrendRespVO getEnergyTrend();

    MeteringCommonRankResDTO getElectProportion();

    MeteringCommonRankResDTO getWaterProportion();

    MeteringCommonRankResDTO getGasRank();

    /**
     * [
     * {
     * "name": "用电",
     * "unit": "kWh",
     * "value": "13"
     * },
     * {
     * "name": "环比上月",
     * "unit": "%",
     * "value": "+1.2"
     * },
     * {
     * "name": "用水",
     * "unit": "t",
     * "value": "5"
     * },
     * {
     * "name": "环比上月",
     * "unit": "%",
     * "value": "-1.4"
     * },
     * {
     * "name": "二氧化碳用量",
     * "unit": "m³",
     * "value": "13"
     * },
     * {
     * "name": "环比上月",
     * "unit": "%",
     * "value": "+1.2"
     * },
     * {
     * "name": "天然气用量",
     * "unit": "m³",
     * "value": "5"
     * },
     * {
     * "name": "环比上月",
     * "unit": "%",
     * "value": "-0.4"
     * },
     * {
     * "name": "氧气用量",
     * "unit": "m³",
     * "value": "13"
     * },
     * {
     * "name": "环比上月",
     * "unit": "%",
     * "value": "+1.2"
     * },
     * {
     * "name": "压缩空气用量",
     * "unit": "m³",
     * "value": "5"
     * },
     * {
     * "name": "环比上月",
     * "unit": "%",
     * "value": "+1.4"
     * }
     * ]
     */

    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getThisMonthEnergyOverview();

    /**
     *[
     *     {
     *         "name": "碳排放量",
     *         "unit": "tCO2e",
     *         "value": "126560"
     *     },
     *     {
     *         "name": "碳减放量",
     *         "unit": "tCO2e",
     *         "value": "106560"
     *     },
     *     {
     *         "name": "折标煤",
     *         "unit": "tCO2",
     *         "value": "6560"
     *     },
     *     {
     *         "name": "等效植树",
     *         "unit": "棵",
     *         "value": "560"
     *     }
     * ]
     */
    List<MeteringEnergyOverviewDataRespDTO> getThisYearEnergyReduction();

    /**
     *{
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ],
     *     "chartdata": {
     *         "光伏用电量": [
     *             50,
     *             120,
     *             70,
     *             100,
     *             50,
     *             60,
     *             40,
     *             100,
     *             50,
     *             160,
     *             60,
     *             70
     *         ],
     *         "充电桩充电量": [
     *             200,
     *             50,
     *             160,
     *             500,
     *             50,
     *             200,
     *             60,
     *             100,
     *             50,
     *             200,
     *             60,
     *             170
     *         ]
     *     }
     * }
     */
    MeteringCommonProportionDataRespDTO getGreenEnergyOverview();

    /**
     *{
     *     "data": {
     *         "碳排量": [
     *             80,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             66
     *         ],
     *         "减排量": [
     *             40,
     *             65,
     *             55,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             10.1,
     *             35,
     *             60,
     *             85
     *         ]
     *     },
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ]
     * }
     */
    MeteringCommonProportionDataRespDTO getGreenEnergyReductioUse();

    /**
     * {
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ],
     *     "chartdata": {
     *         "计划量": [
     *             50,
     *             200,
     *             60,
     *             100,
     *             50,
     *             180,
     *             50,
     *             90,
     *             50,
     *             160,
     *             50,
     *             80
     *         ],
     *         "实际量": [
     *             200,
     *             50,
     *             160,
     *             500,
     *             50,
     *             200,
     *             60,
     *             100,
     *             50,
     *             200,
     *             60,
     *             170
     *         ]
     *     }
     * }
     */
    MeteringCommonProportionDataRespDTO getThisYearEnergySaveTrend();

    /**
     *{
     *     "data": {
     *         "Data 1": [
     *             80,
     *             105,
     *             65,
     *             160.2,
     *             70,
     *             34,
     *             88
     *         ]
     *     },
     *     "xData": [
     *         "24-01",
     *         "24-02",
     *         "24-03",
     *         "24-04",
     *         "24-05",
     *         "24-06",
     *         "24-07"
     *     ]
     * }
     */
    MeteringCommonProportionDataRespDTO getEnergyTrendByType(Integer type);

    /**
     *[
     *     {
     *         "x": "喷漆车间",
     *         "y": 48
     *     },
     *     {
     *         "x": "装焊车间",
     *         "y": 100
     *     },
     *     {
     *         "x": "打砂车间",
     *         "y": 200
     *     },
     *     {
     *         "x": "空压站",
     *         "y": 300
     *     },
     *     {
     *         "x": "危废库",
     *         "y": 490
     *     }
     * ]
     */
    List<Map<String,Object>> getEnergyTopByType(Integer type);

    /**
     *[
     *     {
     *         "name": "光伏板",
     *         "unit": "个",
     *         "value": "660"
     *     },
     *     {
     *         "name": "发电量",
     *         "unit": "kWh",
     *         "value": "54615.00"
     *     },
     *     {
     *         "name": "收益",
     *         "unit": "元",
     *         "value": "510.8"
     *     },
     *     {
     *         "name": "发电时长",
     *         "unit": "h",
     *         "value": "14"
     *     }
     * ]
     */
    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getTodayPhotovoltaics();

    /**
     *{
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ],
     *     "chartdata": {
     *         "发电量": [
     *             500,
     *             2000,
     *             600,
     *             1000,
     *             500,
     *             2000,
     *             600,
     *             1000,
     *             500,
     *             2000,
     *             600,
     *             700
     *         ]
     *     }
     * }
     */
    MeteringCommonProportionDataRespDTO getPowerGenerationAnalysis();


    /**
     *{
     *     "data": {
     *         "发电时长": [
     *             80,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             66
     *         ]
     *     },
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ]
     * }
     */
    MeteringCommonProportionDataRespDTO getPowerGenerationDuration();

    /**
     *[
     *     {
     *         "name": "温度",
     *         "unit": "℃",
     *         "value": "22"
     *     },
     *     {
     *         "name": "湿度",
     *         "unit": "%",
     *         "value": "22"
     *     },
     *     {
     *         "name": "太阳辐射",
     *         "unit": "W/㎡",
     *         "value": "22"
     *     },
     *     {
     *         "name": "日照时长",
     *         "unit": "h",
     *         "value": "12"
     *     }
     * ]
     */
    CommonResult<List<MeteringEnergyOverviewDataRespDTO>> getEnvironmentalMonitoring();

    /**
     *{
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ],
     *     "chartdata": {
     *         "售电": [
     *             50,
     *             200,
     *             60,
     *             100,
     *             50,
     *             200,
     *             60,
     *             100,
     *             50,
     *             200,
     *             60,
     *             70
     *         ],
     *         "自用": [
     *             200,
     *             50,
     *             160,
     *             500,
     *             200,
     *             50,
     *             160,
     *             500,
     *             200,
     *             50,
     *             160,
     *             170
     *         ]
     *     }
     * }
     */
    MeteringCommonProportionDataRespDTO getElectricityAnalysis();

    /**
     *{
     *     "data": {
     *         "收益": [
     *             80,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             90,
     *             85,
     *             160.2,
     *             62,
     *             64,
     *             66
     *         ]
     *     },
     *     "xData": [
     *         "1月",
     *         "2月",
     *         "3月",
     *         "4月",
     *         "5月",
     *         "6月",
     *         "7月",
     *         "8月",
     *         "9月",
     *         "10月",
     *         "11月",
     *         "12月"
     *     ]
     * }
     */
    MeteringCommonProportionDataRespDTO getBenefitAnalysis();
}
