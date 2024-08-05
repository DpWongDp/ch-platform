package com.sn.platform.module.energy.dal.mysql.metering;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigPageReqVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyConfigAnalysisRespVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyDeviceAnalysisRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.*;
import com.sn.platform.module.energy.dal.dataobject.metering.MeteringDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 电表,水表,气表用能 Mapper
 *
 * @author tester11
 */
@Mapper
public interface MeteringMapper extends BaseMapperX<MeteringDO> {

    default PageResult<MeteringDO> selectPage(MeteringPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MeteringDO>()
                .eqIfPresent(MeteringDO::getTotal, reqVO.getTotal())
                .eqIfPresent(MeteringDO::getLastTotal, reqVO.getLastTotal())
                .eqIfPresent(MeteringDO::getType, reqVO.getType())
                .betweenIfPresent(MeteringDO::getCollectionTime, reqVO.getCollectionTime())
                .betweenIfPresent(MeteringDO::getLastCollectionTime, reqVO.getLastCollectionTime())
                .eqIfPresent(MeteringDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(MeteringDO::getValue, reqVO.getValue())
                .eqIfPresent(MeteringDO::getYear, reqVO.getYear())
                .eqIfPresent(MeteringDO::getMonth, reqVO.getMonth())
                .eqIfPresent(MeteringDO::getDay, reqVO.getDay())
                .eqIfPresent(MeteringDO::getHour, reqVO.getHour())
                .eqIfPresent(MeteringDO::getMinute, reqVO.getMinute())
                .eqIfPresent(MeteringDO::getDeviceCode, reqVO.getDeviceCode())
                .betweenIfPresent(MeteringDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MeteringDO::getId));
    }

    default List<MeteringDO> selectList(MeteringExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<MeteringDO>()
                .eqIfPresent(MeteringDO::getTotal, reqVO.getTotal())
                .eqIfPresent(MeteringDO::getLastTotal, reqVO.getLastTotal())
                .eqIfPresent(MeteringDO::getType, reqVO.getType())
                .betweenIfPresent(MeteringDO::getCollectionTime, reqVO.getCollectionTime())
                .betweenIfPresent(MeteringDO::getLastCollectionTime, reqVO.getLastCollectionTime())
                .eqIfPresent(MeteringDO::getUnitPrice, reqVO.getUnitPrice())
                .eqIfPresent(MeteringDO::getValue, reqVO.getValue())
                .eqIfPresent(MeteringDO::getYear, reqVO.getYear())
                .eqIfPresent(MeteringDO::getMonth, reqVO.getMonth())
                .eqIfPresent(MeteringDO::getDay, reqVO.getDay())
                .eqIfPresent(MeteringDO::getHour, reqVO.getHour())
                .eqIfPresent(MeteringDO::getMinute, reqVO.getMinute())
                .eqIfPresent(MeteringDO::getDeviceCode, reqVO.getDeviceCode())
                .betweenIfPresent(MeteringDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(MeteringDO::getId));
    }
    BigDecimal selectByStatisticsValue(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);

    /**
     * 根据时间和设备编号返回能源消耗
     *
     * @author LG
     */
    MeteringDeviceRespVO statisticsDeviceByDateCount(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);
    /**
     * 根据时间和设备id返回能源消耗
     *
     * @author LG
     */
    MeteringDeviceRespVO getStatisticsDeviceByCount(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);
    /**
     * 根据时间和设备编号返回标准煤
     *
     * @author LG
     */
    MeteringDeviceRespVO statisticsDeviceStandardByDateCount(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);
    /**
     * 根据查询条件
     * @param page 分页参数
     * @param deviceReportHistoryReqVO 请求参数
     * @return {@link IPage <DeviceDO>}
     * @author LG
     */
    IPage<MeteringDO> selectPageByDevice(Page<MeteringDO> page, @Param("reqVO") DeviceReportHistoryReqVO deviceReportHistoryReqVO);
    /**
     * 根据查询条件
     * @param
     * @param deviceReportHistoryReqVO 请求参数
     * @return {@link IPage <DeviceDO>}
     * @author LG
     */
    List<MeteringDO> selectByDeviceList( @Param("reqVO") DeviceReportHistoryReqVO deviceReportHistoryReqVO);
    /**
     * 根据时间和设备编号返回能源消耗
     *
     * @author LG
     */
    MeteringDeviceRespVO statisticsDevicesCounts( @Param("startTime") String startTime, @Param("endTime") String endTime,@Param("type") Integer type, @Param("deviceCode") List<String> deviceCode);
    /**
     * 根据时间和区域id返回能源消耗
     *
     * @author LG
     */
    MeteringDeviceRespVO getStatisticsLocalCounts(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);
    /**
    *
    * @param type 日期type
    * @param energyType 能源类型
    * @param deviceCodes 设备编码逗号分割
    * @param startTime 开始时间
    * @param endTime 结束时间
    * @return {@link List< MeteringCountRespVO>}
    * @author ZHH
    */
    List<MeteringCountRespVO> statisticsEventByDateCount(@Param("type") int type, @Param("energyType") int energyType, @Param("deviceCodes") String deviceCodes, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 根据时间统计费用
     *
     */
    BigDecimal selectCountEnergyCost(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
    /**
     * 根据时间统计碳排放量
     *
     */
    BigDecimal selectCountEnergyCarbonEmissions(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
    /**
     * 根据时间统计碳排放量
     *
     * @author LG
     */
    MeteringDeviceRespVO statisticsCarbonByDateCount(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);
    /**
     * 根据时间和区域统计碳排放量
     *
     * @author LG
     */
    MeteringDeviceRespVO statisticsCarbonByLocalCount(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);

    List<MeteringPlaceTopRespVO> getRankByType(@Param("type") Integer type);

    List<MeteringEnergyRankingRespVO> meteringOverviewEnergyRanking(@Param("type") String type, @Param("energyType") Integer energyType);

    BigDecimal selectByStatisticsDeviceValue(@Param("req") MeteringEnergyReqVO meteringEnergyReqVO);

    IPage<EfficiencyDeviceAnalysisRespVO> selectEfficiencyDevicePage(Page<EfficiencyDeviceAnalysisRespVO> page,@Param("reqVO") DivisionConfigPageReqVO reqVO);

    EfficiencyDeviceAnalysisRespVO selectEfficiencyDeviceOne(@Param("reqVO") DivisionConfigPageReqVO reqVO);
    List<EfficiencyDeviceAnalysisRespVO> selectEfficiencyDeviceByList(@Param("reqVO") DivisionConfigPageReqVO reqVO);
    List<EfficiencyConfigAnalysisRespVO> selectEfficiencyEnergyByList(@Param("reqVO") DivisionConfigPageReqVO reqVO);
    IPage<EfficiencyConfigAnalysisRespVO> selectEfficiencyEnergyPage(Page<EfficiencyConfigAnalysisRespVO> page,@Param("reqVO") DivisionConfigPageReqVO reqVO);

}
