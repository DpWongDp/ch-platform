package com.sn.platform.module.energy.service.metering;

import com.sn.platform.module.energy.controller.admin.metering.vo.*;

import java.util.List;

/**
 * 用能 Service 接口
 *
 * @author 广西文船
 */
public interface MeteringOverviewService {

    /**
     * 今年(电,水,气,费用,碳排放量,碳减排放量)-能耗概览
     * @param
     */
    List<MeteringOverviewYearRespVO> meteringOverviewYear();

    /**
     * 能耗总体趋势
     * @param
     */
    List<MeteringOverviewAnalysisRespVO> meteringOverviewAnalysis(MeteringOverviewReqVO reqVO);

    /**
     * 本年基准值对比-能耗概览
     * @param
     */
    List<MeteringOverviewByBaseRespVO> meteringOverviewAnalysisByBaseValue();

    /**
    * 生产工艺流程-能耗趋势-统计近七天(图表
    * @param meteringCountReqVO 详见对象
    * @return {@link List< MeteringCountRespVO>}
    * @author ZHH
    */
    List<MeteringCountRespVO> meteringOverviewSevenAnalysis(MeteringCountReqVO meteringCountReqVO);

    /**
     * 设备统计-能耗统计-碳排量分析
     */
    MeteringCarbonAnalysisRespVO meteringOverviewCarbonAnalysis(String type);

    /**
     * 设备统计-能耗统计-清洁能源发电量
     */
    MeteringEnergyGenerationRespVO meteringOverviewEnergyGeneration(String type);

    List<MeteringPlaceTopRespVO> getRankByType(Integer type);

    /**
    * 统计车间能耗排行
    * @param dateType
    * @return {@link MeteringEnergyRankingRespVO}
    * @author ZHH
    */
    List<MeteringEnergyRankingRespVO> meteringOverviewEnergyRanking(String dateType);

    /**
     * 统计设备能耗总量
     * @param reqVO 包含设备类型即起止时间 若传入类型为null，则查所有
     * @return 设备类型及能耗总量
     */
    MeteringTotalRespVO meteringOverviewTotal(MeteringTotalReqVO reqVO);

    /**
     * 获取所有设备能源总费用
     * @param reqVO 包含开始时间和结束时间
     * @return 起止时间和设备能源总费用
     */
    MeteringTotalCostsRespVO getTotalEnergyCosts(MeteringTotalCostsReqVO reqVO);

    /**
     * 获取总能耗分组信息
     * @param reqVO 包含设备类型、起止时间、日期类型(用于获取分桶维度)
     * @return 总能耗日期直方图信息
     */
    MeteringOverviewAnalysisRespVO getEnergyConsumptionByDateGroup(MeteringDateHistogramReqVO reqVO);

    /**
     * 根据区域id集合和设备类型获取区域总能耗
     * @param reqVO 包含区域id集合、能源类型、起止时间
     * @return 各区域总能耗信息
     */
    List<MeteringLocationRespVO> getLocationEnergyConsumption(MeteringLocationReqVO reqVO);




}
