package com.sn.platform.module.energy.service.carbonneutralizeelectricity;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonNeutralizeElectricityUpdateReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringChargeBenefitStaticVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringChargePageReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringEnergyPageReqVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.MeteringPowerBenefitStaticVO;
import com.sn.platform.module.energy.convert.carbonneutralizeelectricity.CarbonNeutralizeElectricityConvert;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralizeelectricity.CarbonNeutralizeElectricityMapper;
import com.sn.platform.module.energy.enums.carbondataconfiguration.EnergyDeviceTypeEnum;
import com.sn.platform.module.energy.enums.carbonneutralize.CarbonNeutralizeTypeEnum;
import com.sn.platform.module.energy.enums.carbonpricedata.UseStateEnum;
import com.sn.platform.module.energy.service.metering.MeteringChargeStationService;
import com.sn.platform.module.energy.service.metering.MeteringPhotovoltaicService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_NEUTRALIZE_ELECTRICITY_NOT_EXISTS;

/**
 * 碳中和-充电/光伏 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonNeutralizeElectricityServiceImpl implements CarbonNeutralizeElectricityService {

    private final CarbonNeutralizeElectricityMapper carbonNeutralizeElectricityMapper;
    private final MeteringPhotovoltaicService meteringPhotovoltaicService;
    private final CarbonDataConfigurationMapper carbonDataConfigurationMapper;
    private final MeteringChargeStationService meteringChargeStationService;

    public CarbonNeutralizeElectricityServiceImpl(CarbonNeutralizeElectricityMapper carbonNeutralizeElectricityMapper,
                                                  MeteringPhotovoltaicService meteringPhotovoltaicService,
                                                  CarbonDataConfigurationMapper carbonDataConfigurationMapper,
                                                  MeteringChargeStationService meteringChargeStationService){
        this.carbonNeutralizeElectricityMapper = carbonNeutralizeElectricityMapper;
        this.meteringPhotovoltaicService = meteringPhotovoltaicService;
        this.carbonDataConfigurationMapper = carbonDataConfigurationMapper;
        this.meteringChargeStationService = meteringChargeStationService;
    }


    @Override
    public Long createCarbonNeutralizeElectricity(CarbonNeutralizeElectricityCreateReqVO createReqVO) {
        // 插入
        CarbonNeutralizeElectricityDO carbonNeutralizeElectricity = CarbonNeutralizeElectricityConvert.INSTANCE.convert(createReqVO);
        carbonNeutralizeElectricityMapper.insert(carbonNeutralizeElectricity);
        // 返回
        return carbonNeutralizeElectricity.getId();
    }

    @Override
    public void updateCarbonNeutralizeElectricity(CarbonNeutralizeElectricityUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonNeutralizeElectricityExists(updateReqVO.getId());
        // 更新
        CarbonNeutralizeElectricityDO updateObj = CarbonNeutralizeElectricityConvert.INSTANCE.convert(updateReqVO);
        carbonNeutralizeElectricityMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonNeutralizeElectricity(Long id) {
        // 校验存在
        validateCarbonNeutralizeElectricityExists(id);
        // 删除
        carbonNeutralizeElectricityMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonNeutralizeElectricityDO validateCarbonNeutralizeElectricityExists(Long id) {
        CarbonNeutralizeElectricityDO result = carbonNeutralizeElectricityMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_NEUTRALIZE_ELECTRICITY_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonNeutralizeElectricity(Set<Long> ids) {
        // 校验存在
        validateCarbonNeutralizeElectricityExists(ids);
        // 删除
        carbonNeutralizeElectricityMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonNeutralizeElectricityDO> validateCarbonNeutralizeElectricityExists(Set<Long> ids) {
        List<CarbonNeutralizeElectricityDO> resultList = carbonNeutralizeElectricityMapper
            .selectList(CarbonNeutralizeElectricityDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonNeutralizeElectricityDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_NEUTRALIZE_ELECTRICITY_NOT_EXISTS.getCode(),
            CARBON_NEUTRALIZE_ELECTRICITY_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonNeutralizeElectricityDO getCarbonNeutralizeElectricity(Long id) {
        return carbonNeutralizeElectricityMapper.selectById(id);
    }

    @Override
    public List<CarbonNeutralizeElectricityDO> getCarbonNeutralizeElectricityList(Collection<Long> ids) {
        return carbonNeutralizeElectricityMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonNeutralizeElectricityDO> getCarbonNeutralizeElectricityPage(CarbonNeutralizeElectricityPageReqVO pageReqVO) {
        return carbonNeutralizeElectricityMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonNeutralizeElectricityDO> getCarbonNeutralizeElectricityList(CarbonNeutralizeElectricityExportReqVO exportReqVO) {
        return carbonNeutralizeElectricityMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonNeutralizeElectricityDO> getAllCarbonNeutralizeElectricityList() {
        return carbonNeutralizeElectricityMapper.selectList(new CarbonNeutralizeElectricityExportReqVO());
    }

    @Override
    public void solarPowerAndChargingDataJob() {
        // 获取当前配置的碳排因子
        CarbonDataConfigurationDO config = carbonDataConfigurationMapper.selectOne(Wrappers.<CarbonDataConfigurationDO>lambdaQuery()
                .eq(CarbonDataConfigurationDO::getType, EnergyDeviceTypeEnum.ELECTRICITY.getValue())
                .eq(CarbonDataConfigurationDO::getStatus, UseStateEnum.USE.ordinal()));

        // 生成光伏排减数据
        // 获取光伏最新统计数据
        CarbonNeutralizeElectricityDO electricityInfo = carbonNeutralizeElectricityMapper.selectOne(Wrappers
                .<CarbonNeutralizeElectricityDO>lambdaQuery()
                .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()))
                .orderByDesc(CarbonNeutralizeElectricityDO::getCountTime).last(" LIMIT 1 "));

        if(null == electricityInfo){
            // 不存在数据则从上个月开始统计到昨天
            getSolarPowerData(DateUtil.beginOfMonth(new Date()), Optional.ofNullable(config.getCarbonDioxide()).map(Double::valueOf)
                    .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO));
        }else {
            // 存在数据则直接从 统计的时间+1天 统计到昨天
            getSolarPowerData(DateUtil.beginOfDay(
                    DateUtil.offsetDay(DateTime.of(LocalDateTimeUtils.getTimestamp(electricityInfo.getCountTime())), 1)
            ), Optional.ofNullable(config.getCarbonDioxide()).map(Double::valueOf)
                    .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO));
        }

        // 生成充电排减数据
        // 获取充电最新统计数据
        CarbonNeutralizeElectricityDO chargingInfo = carbonNeutralizeElectricityMapper.selectOne(Wrappers
                .<CarbonNeutralizeElectricityDO>lambdaQuery()
                .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))
                .orderByDesc(CarbonNeutralizeElectricityDO::getCountTime).last(" LIMIT 1 "));

        if(null == chargingInfo){
            // 不存在数据则从上个月开始统计到昨天
            getChargingData(DateUtil.beginOfMonth(new Date()), Optional.ofNullable(config.getCarbonDioxide()).map(Double::valueOf)
                    .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO));
        }else {
            // 存在数据则直接从 统计的时间+1天 统计到昨天
            getChargingData(DateUtil.beginOfDay(
                    DateUtil.offsetDay(DateTime.of(LocalDateTimeUtils.getTimestamp(chargingInfo.getCountTime())), 1)
            ), Optional.ofNullable(config.getCarbonDioxide()).map(Double::valueOf)
                    .map(BigDecimal::valueOf).orElse(BigDecimal.ZERO));
        }
    }

    /**
     * 生成光伏排减数据
     * @param startTime 开始时间
     * @param divisor 碳排因子
     */
    private void getSolarPowerData(DateTime startTime, BigDecimal divisor){
        // 结束时间永远是昨天，因为今天的数据还没有统计好
        DateTime endTime =  DateUtil.beginOfDay(DateUtil.offsetDay(new Date(), -1));
        // 如果开始时间大于结束时间说明不在处理时间内，则不再进行处理
        if(startTime.compareTo(endTime) > 0){
            return;
        }
        do{
            MeteringEnergyPageReqVO vo = new MeteringEnergyPageReqVO();
            vo.setPageNo(1);
            vo.setPageSize(999);
            vo.setBeginTime(DateUtil.formatDateTime(DateUtil.beginOfDay(startTime)));
            vo.setEndTime(DateUtil.formatDateTime(DateUtil.endOfDay(startTime)));
            vo.setDateType(DateTypeEnum.HOUR.getValue());
            List<MeteringPowerBenefitStaticVO> result = meteringPhotovoltaicService.electBenefitStatic(vo).getList();

            if(null != result){
                // 新增碳中和数据
                CarbonNeutralizeElectricityCreateReqVO reqVO = new CarbonNeutralizeElectricityCreateReqVO();
                reqVO.setNeutralizeTradingType(Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()));
                reqVO.setCountTime(startTime.toLocalDateTime());
                reqVO.setElectricityNum(result.stream().map(MeteringPowerBenefitStaticVO::getTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));
                reqVO.setCarbonNum(reqVO.getElectricityNum().multiply(divisor));
                createCarbonNeutralizeElectricity(reqVO);
            }
            // 加一天
            startTime = DateUtil.offsetDay(startTime, 1);
        }while (startTime.compareTo(endTime) <= 0);
    }

    /**
     * 生成充电排减数据
     * @param startTime 开始时间
     * @param divisor 碳排因子
     */
    private void getChargingData(DateTime startTime, BigDecimal divisor){
        // 结束时间永远是昨天，因为今天的数据还没有统计好
        DateTime endTime =  DateUtil.beginOfDay(DateUtil.offsetDay(new Date(), -1));
        // 如果开始时间大于结束时间说明不在处理时间内，则不再进行处理
        if(startTime.compareTo(endTime) > 0){
            return;
        }
        do{
            MeteringChargePageReqVO vo = new MeteringChargePageReqVO();
            vo.setPageNo(1);
            vo.setPageSize(999);
            vo.setBeginTime(DateUtil.formatDateTime(DateUtil.beginOfDay(startTime)));
            vo.setEndTime(DateUtil.formatDateTime(DateUtil.endOfDay(startTime)));
            vo.setDateType(DateTypeEnum.HOUR.getValue());
            List<MeteringChargeBenefitStaticVO> result = meteringChargeStationService.electBenefitStatic(vo).getList();

            if(null != result){
                // 新增碳中和数据
                CarbonNeutralizeElectricityCreateReqVO reqVO = new CarbonNeutralizeElectricityCreateReqVO();
                reqVO.setNeutralizeTradingType(Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()));
                reqVO.setCountTime(startTime.toLocalDateTime());
                reqVO.setElectricityNum(result.stream().map(MeteringChargeBenefitStaticVO::getTotal)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));
                reqVO.setCarbonNum(reqVO.getElectricityNum().multiply(divisor));
                createCarbonNeutralizeElectricity(reqVO);
            }
            // 加一天
            startTime = DateUtil.offsetDay(startTime, 1);
        }while (startTime.compareTo(endTime) <= 0);
    }
}
