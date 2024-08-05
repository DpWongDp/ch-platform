package com.sn.platform.module.energy.service.carbonneutralize;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.DateTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.*;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.*;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonReduceQuantityCountVO;
import com.sn.platform.module.energy.convert.carbonneutralize.CarbonNeutralizeConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralize.CarbonNeutralizeDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import com.sn.platform.module.energy.dal.dataobject.carbontarget.CarbonTargetDO;
import com.sn.platform.module.energy.dal.mysql.carbonccerdetail.CarbonCcerDetailMapper;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import com.sn.platform.module.energy.dal.mysql.carbonletout.CarbonLetOutMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralize.CarbonNeutralizeMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralizeelectricity.CarbonNeutralizeElectricityMapper;
import com.sn.platform.module.energy.dal.mysql.carbonpricedata.CarbonPriceDataMapper;
import com.sn.platform.module.energy.dal.mysql.carbonquota.CarbonQuotaMapper;
import com.sn.platform.module.energy.dal.mysql.carbontarget.CarbonTargetMapper;
import com.sn.platform.module.energy.enums.DictTypeConstants;
import com.sn.platform.module.energy.enums.carbondataconfiguration.EnergyDeviceTypeEnum;
import com.sn.platform.module.energy.enums.carbonneutralize.BuyTypeEnum;
import com.sn.platform.module.energy.enums.carbonneutralize.CarbonNeutralizeTypeEnum;
import com.sn.platform.module.energy.enums.carbonneutralize.CarbonTreeCompute;
import com.sn.platform.module.energy.enums.carbonpricedata.UseStateEnum;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataReqDTO;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_NEUTRALIZE_NOT_EXISTS;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_TRADING_CODE_EXISTS;

/**
 * 碳中和 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonNeutralizeServiceImpl implements CarbonNeutralizeService {

    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private CarbonNeutralizeMapper carbonNeutralizeMapper;
    @Resource
    private CarbonCcerDetailMapper carbonCcerDetailMapper;
    @Resource
    private CarbonNeutralizeElectricityMapper carbonNeutralizeElectricityMapper;
    @Resource
    private CarbonQuotaMapper carbonQuotaMapper;
    @Resource
    private CarbonLetOutMapper carbonLetOutMapper;
    @Resource
    private CarbonPriceDataMapper carbonPriceDataMapper;
    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;
    @Resource
    private CarbonTargetMapper carbonTargetMapper;

    @Override
    public Long createCarbonNeutralize(CarbonNeutralizeCreateReqVO createReqVO) {
        // 校验交易单号
        validateTradingCode(createReqVO.getTradingCode());
        // 插入
        CarbonNeutralizeDO carbonNeutralize = CarbonNeutralizeConvert.INSTANCE.convert(createReqVO);
        carbonNeutralizeMapper.insert(carbonNeutralize);
        // 返回
        return carbonNeutralize.getId();
    }

    @Override
    public void updateCarbonNeutralize(CarbonNeutralizeUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonNeutralizeExists(updateReqVO.getId());
        // 更新
        CarbonNeutralizeDO updateObj = CarbonNeutralizeConvert.INSTANCE.convert(updateReqVO);
        carbonNeutralizeMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonNeutralize(Long id) {
        // 校验存在
        validateCarbonNeutralizeExists(id);
        // 删除
        carbonNeutralizeMapper.deleteById(id);
    }

    private void validateTradingCode(String tradingCode){
        Long count = carbonNeutralizeMapper.selectCount(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
                .eq(CarbonNeutralizeDO::getTradingCode, tradingCode));
        if(count > 0){
            throw exception(CARBON_TRADING_CODE_EXISTS);
        }
    }

    @SuppressWarnings("ALL")
    private CarbonNeutralizeDO validateCarbonNeutralizeExists(Long id) {
        CarbonNeutralizeDO result = carbonNeutralizeMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_NEUTRALIZE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonNeutralize(Set<Long> ids) {
        // 校验存在
        validateCarbonNeutralizeExists(ids);
        // 删除
        carbonNeutralizeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonNeutralizeDO> validateCarbonNeutralizeExists(Set<Long> ids) {
        List<CarbonNeutralizeDO> resultList = carbonNeutralizeMapper
                .selectList(CarbonNeutralizeDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(CarbonNeutralizeDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    CARBON_NEUTRALIZE_NOT_EXISTS.getCode(),
                    CARBON_NEUTRALIZE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonNeutralizeDO getCarbonNeutralize(Long id) {
        return carbonNeutralizeMapper.selectById(id);
    }

    @Override
    public List<CarbonNeutralizeDO> getCarbonNeutralizeList(Collection<Long> ids) {
        return carbonNeutralizeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonNeutralizeDO> getCarbonNeutralizePage(CarbonNeutralizePageReqVO pageReqVO) {
        return carbonNeutralizeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonNeutralizeDO> getCarbonNeutralizeList(CarbonNeutralizeExportReqVO exportReqVO) {
        return carbonNeutralizeMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonNeutralizeDO> getAllCarbonNeutralizeList() {
        return carbonNeutralizeMapper.selectList(new CarbonNeutralizeExportReqVO());
    }

    @Override
    public List<CountDeviceTypeCompareVO> countCarbonPath() {
        List<CountDeviceTypeCompareVO> result = new ArrayList<>();
        // 获取字典
        DictDataReqDTO dictDataReqDTO = new DictDataReqDTO();
        dictDataReqDTO.setDictType(DictTypeConstants.ENERGY_NEUTRALIZE_TRADING_TYPE);
        List<DictDataRespDTO> dictList = dictDataApi.getDictList(dictDataReqDTO).getCheckedData();
        if (ArrayUtil.isEmpty(dictList)) {
            // 字典无数据直接返回
            return result;
        }
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());
        for (DictDataRespDTO dict : dictList) {
            CountDeviceTypeCompareVO vo = new CountDeviceTypeCompareVO();
            vo.setDictValue(dict.getValue());
            vo.setDictLabel(dict.getLabel());
            //碳交易、绿证、绿电
            if (CarbonNeutralizeTypeEnum.CARBON_1.getValue().equals(dict.getValue()) || CarbonNeutralizeTypeEnum.CARBON_2.getValue().equals(dict.getValue())
                    || CarbonNeutralizeTypeEnum.CARBON_3.getValue().equals(dict.getValue())) {
                List<CarbonNeutralizeDO> list = carbonNeutralizeMapper.selectList(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
                        .eq(CarbonNeutralizeDO::getNeutralizeTradingType, Integer.valueOf(dict.getValue()))
                        .between(CarbonNeutralizeDO::getTradingTime, startTime, endTime));
                vo.setThisCarbon(list.stream()
                        .map(e -> {
                            if (Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType())) {
                                e.setCarbon(BigDecimal.ZERO.add(e.getCarbon()));
                            }
                            if (Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType())) {
                                e.setCarbon(BigDecimal.ZERO.subtract(e.getCarbon()));
                            }
                            return e.getCarbon();
                        })
                        .reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            // CCER
            if (CarbonNeutralizeTypeEnum.CARBON_4.getValue().equals(dict.getValue())) {
                List<CarbonCcerDetailDO> list = carbonCcerDetailMapper.selectList(Wrappers.<CarbonCcerDetailDO>lambdaQuery()
                        .between(CarbonCcerDetailDO::getSignTime, startTime, endTime));
                vo.setThisCarbon(list.stream().map(CarbonCcerDetailDO::getCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            // 光伏、充电
            if (CarbonNeutralizeTypeEnum.CARBON_5.getValue().equals(dict.getValue()) || CarbonNeutralizeTypeEnum.CARBON_6.getValue().equals(dict.getValue())) {
                List<CarbonNeutralizeElectricityDO> list = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType, Integer.valueOf(dict.getValue()))
                        .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime));
                vo.setThisCarbon(list.stream().map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            result.add(vo);
        }
        return result;
    }

    @Override
    public CarbonAccountVO countCarbonAccount() {
        CarbonAccountVO vo = new CarbonAccountVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        vo.setCarbonBalance(Optional.ofNullable(carbonQuotaMapper
                .selectOne(Wrappers.<CarbonQuotaDO>lambdaQuery().between(CarbonQuotaDO::getCountTime, startTime, endTime))
                ).map(CarbonQuotaDO::getCarbon).orElse(BigDecimal.ZERO));

        vo.setCarbonLetOut(carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        vo.setProfit(vo.getCarbonBalance().subtract(vo.getCarbonLetOut()));

        vo.setProfitValue(Optional.ofNullable(carbonPriceDataMapper.selectOne(Wrappers.<CarbonPriceDataDO>lambdaQuery()
                .eq(CarbonPriceDataDO::getUseState, UseStateEnum.USE.ordinal())))
                .map(CarbonPriceDataDO::getPrice)
                .orElse(BigDecimal.ZERO)
                .multiply(vo.getProfit()).setScale(2, RoundingMode.HALF_UP));

        vo.setCarbonTrading(carbonNeutralizeMapper.selectList(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
                        .eq(CarbonNeutralizeDO::getNeutralizeTradingType, Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_1.getValue()))
                        .between(CarbonNeutralizeDO::getTradingTime, startTime, endTime)).stream()
                .map(e -> {
                    if (Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType())) {
                        e.setCarbon(BigDecimal.ZERO.add(e.getCarbon()));
                    }
                    if (Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType())) {
                        e.setCarbon(BigDecimal.ZERO.subtract(e.getCarbon()));
                    }
                    return e.getCarbon();
                }).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setCarbonCcer(carbonCcerDetailMapper.selectList(Wrappers.<CarbonCcerDetailDO>lambdaQuery()
                        .between(CarbonCcerDetailDO::getSignTime, startTime, endTime)).stream()
                .map(CarbonCcerDetailDO::getCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        return vo;
    }

    @Override
    public CarbonAssetsVO countCarbonAssets() {
        CarbonAssetsVO vo = new CarbonAssetsVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        // 本年政府分配碳配额-本年碳排放+碳交易+绿电+绿证+光伏用电*碳排因子
        BigDecimal balance = Optional.ofNullable(carbonQuotaMapper
                .selectOne(Wrappers.<CarbonQuotaDO>lambdaQuery().between(CarbonQuotaDO::getCountTime, startTime, endTime))
                ).map(CarbonQuotaDO::getCarbon).orElse(BigDecimal.ZERO);

        BigDecimal letOut = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal trading = carbonNeutralizeMapper.selectList(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
                        .in(CarbonNeutralizeDO::getNeutralizeTradingType, Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_1.getValue()),
                                Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_2.getValue()), Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_3.getValue()))
                        .between(CarbonNeutralizeDO::getTradingTime, startTime, endTime)).stream()
                .map(e -> {
                    if (Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType())) {
                        e.setCarbon(BigDecimal.ZERO.add(e.getCarbon()));
                    }
                    if (Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType())) {
                        e.setCarbon(BigDecimal.ZERO.subtract(e.getCarbon()));
                    }
                    return e.getCarbon();
                }).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal electricity = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .in(CarbonNeutralizeElectricityDO::getNeutralizeTradingType, CarbonNeutralizeTypeEnum.CARBON_5.getValue(),
                                CarbonNeutralizeTypeEnum.CARBON_6.getValue())
                        .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setCarbonBalance(balance.subtract(letOut).add(trading).add(electricity));

        vo.setCarbonCcer(carbonCcerDetailMapper.selectList(Wrappers.<CarbonCcerDetailDO>lambdaQuery()
                        .between(CarbonCcerDetailDO::getSignTime, startTime, endTime)).stream()
                .map(CarbonCcerDetailDO::getCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setCarbonTotal(vo.getCarbonBalance().add(vo.getCarbonCcer()));
        vo.setCarbonBalanceScale(vo.getCarbonTotal().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonBalance().multiply(BigDecimal.valueOf(100)).divide(vo.getCarbonTotal(), 2, RoundingMode.HALF_UP));
        vo.setCarbonCcerScale(vo.getCarbonTotal().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonCcer().multiply(BigDecimal.valueOf(100)).divide(vo.getCarbonTotal(), 2, RoundingMode.HALF_UP));
        return vo;
    }

    @Override
    public CarbonTendencyCountVO countCarbonTendency(Integer buyType) {
        CarbonTendencyCountVO vo = new CarbonTendencyCountVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());
        List<CarbonNeutralizeDO> list = carbonNeutralizeMapper.selectList(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
                .eq(CarbonNeutralizeDO::getNeutralizeTradingType, Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_1.getValue()))
                .between(CarbonNeutralizeDO::getTradingTime, startTime, endTime));

        vo.setBuyCarbon(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType()))
                .map(CarbonNeutralizeDO::getCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setBuyCarbonPrice(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType()))
                .map(CarbonNeutralizeDO::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setSellCarbon(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType()))
                .map(CarbonNeutralizeDO::getCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setSellCarbonPrice(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType()))
                .map(CarbonNeutralizeDO::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add));

        List<String> monthTime = new ArrayList<>();
        List<BigDecimal> quantityValues = new ArrayList<>();
        List<BigDecimal> priceValues = new ArrayList<>();
        do {
            LocalDateTime monthStartTime = DateUtil.beginOfMonth(startTime).toLocalDateTime();
            LocalDateTime monthEndTime = DateUtil.endOfMonth(startTime).toLocalDateTime();
            monthTime.add(DateUtil.format(monthStartTime, "M"));
            if (Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(buyType)) {
                quantityValues.add(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType()))
                        .filter(e -> monthStartTime.compareTo(e.getTradingTime()) <= 0
                                && monthEndTime.compareTo(e.getTradingTime()) >= 0).map(CarbonNeutralizeDO::getCarbon)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));

                priceValues.add(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType()))
                        .filter(e -> monthStartTime.compareTo(e.getTradingTime()) <= 0
                                && monthEndTime.compareTo(e.getTradingTime()) >= 0).map(CarbonNeutralizeDO::getPrice)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));
            } else if(Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(buyType)){
                quantityValues.add(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType()))
                        .filter(e -> monthStartTime.compareTo(e.getTradingTime()) <= 0
                                && monthEndTime.compareTo(e.getTradingTime()) >= 0).map(CarbonNeutralizeDO::getCarbon)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));

                priceValues.add(list.stream().filter(e -> Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType()))
                        .filter(e -> monthStartTime.compareTo(e.getTradingTime()) <= 0
                                && monthEndTime.compareTo(e.getTradingTime()) >= 0).map(CarbonNeutralizeDO::getPrice)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));
            }else {
                // 如果非上面两个值，则一起计算
                quantityValues.add(list.stream().filter(e -> monthStartTime.compareTo(e.getTradingTime()) <= 0
                                && monthEndTime.compareTo(e.getTradingTime()) >= 0).map(CarbonNeutralizeDO::getCarbon)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));

                priceValues.add(list.stream().filter(e -> monthStartTime.compareTo(e.getTradingTime()) <= 0
                                && monthEndTime.compareTo(e.getTradingTime()) >= 0).map(CarbonNeutralizeDO::getPrice)
                        .reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            // 加一个月
            startTime = DateUtil.offsetMonth(startTime, 1);
        } while (startTime.compareTo(DateUtil.endOfMonth(endTime)) <= 0);
        vo.setMonthTime(monthTime);
        vo.setQuantityValues(quantityValues);
        vo.setPriceValues(priceValues);
        return vo;
    }

    @Override
    public CarbonManageCountVO countCarbonManage() {
        CarbonManageCountVO vo = new CarbonManageCountVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        BigDecimal price = Optional.ofNullable(carbonPriceDataMapper.selectOne(Wrappers.<CarbonPriceDataDO>lambdaQuery()
                .eq(CarbonPriceDataDO::getUseState, UseStateEnum.USE.ordinal())))
                .map(CarbonPriceDataDO::getPrice).orElse(BigDecimal.ZERO);

        vo.setCarbonQuota(Optional.ofNullable(carbonQuotaMapper
                .selectOne(Wrappers.<CarbonQuotaDO>lambdaQuery().between(CarbonQuotaDO::getCountTime, startTime, endTime))
                ).map(CarbonQuotaDO::getCarbon).orElse(BigDecimal.ZERO));
        vo.setCarbonQuotaPrice(price.multiply(vo.getCarbonQuota()).setScale(2, RoundingMode.HALF_UP));

        vo.setCcerQuota(carbonCcerDetailMapper.selectList(Wrappers.<CarbonCcerDetailDO>lambdaQuery()
                        .between(CarbonCcerDetailDO::getSignTime, startTime, endTime)).stream()
                .map(CarbonCcerDetailDO::getCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));
        vo.setCcerQuotaPrice(price.multiply(vo.getCcerQuota()).setScale(2, RoundingMode.HALF_UP));

        vo.setCarbonTrading(carbonNeutralizeMapper.selectList(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
                .eq(CarbonNeutralizeDO::getNeutralizeTradingType, Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_1.getValue()))
                .between(CarbonNeutralizeDO::getTradingTime, startTime, endTime)).stream()
                .map(e -> {
                    if (Integer.valueOf(BuyTypeEnum.BUY.getValue()).equals(e.getBuyerType())) {
                        e.setCarbon(BigDecimal.ZERO.add(e.getCarbon()));
                    }
                    if (Integer.valueOf(BuyTypeEnum.SELL.getValue()).equals(e.getBuyerType())) {
                        e.setCarbon(BigDecimal.ZERO.subtract(e.getCarbon()));
                    }
                    return e.getCarbon();
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        vo.setCarbonTradingPrice(price.multiply(vo.getCarbonTrading()).setScale(2, RoundingMode.HALF_UP));
        return vo;
    }

    @Override
    public CarbonMonthOutReduceVO countCarbonMonthOutReduce() {
        CarbonMonthOutReduceVO vo = new CarbonMonthOutReduceVO();
        // 当前时间
        DateTime startTime = DateUtil.beginOfMonth(new Date());
        DateTime endTime = DateUtil.endOfMonth(new Date());
        // 当前时间 - 1个月
        DateTime monthStartTime = DateUtil.offsetMonth(startTime, -1);
        DateTime monthEndTime = DateUtil.offsetMonth(endTime, -1);
        // 当前时间 - 1年
        DateTime yearStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
        DateTime yearEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);

        // 碳排放模块
        vo.setCarbonLetOut(carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO,BigDecimal::add));

        BigDecimal lastMonth = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, monthStartTime, monthEndTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setCarbonLetOutMonthQoq(lastMonth);

        BigDecimal lastYear = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                        .between(CarbonLetOutDO::getCountTime, yearStartTime, yearEndTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setCarbonLetOutYearYoy(lastYear);

        vo.setCarbonLetOutQoq(lastMonth.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonLetOut().subtract(lastMonth).multiply(BigDecimal.valueOf(100)).divide(lastMonth, 2,
                        RoundingMode.HALF_UP));

        vo.setCarbonLetOutYoy(lastYear.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonLetOut().subtract(lastYear).multiply(BigDecimal.valueOf(100)).divide(lastYear, 2,
                        RoundingMode.HALF_UP));

        // 碳减排模块
        vo.setCarbonReduce(carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

        lastMonth = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .between(CarbonNeutralizeElectricityDO::getCountTime, monthStartTime, monthEndTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setCarbonReduceMonthQoq(lastMonth);

        lastYear = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .between(CarbonNeutralizeElectricityDO::getCountTime, yearStartTime, yearEndTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setCarbonReduceYearYoy(lastYear);

        vo.setCarbonReduceQoq(lastMonth.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonReduce().subtract(lastMonth).multiply(BigDecimal.valueOf(100)).divide(lastMonth, 2,
                        RoundingMode.HALF_UP));

        vo.setCarbonReduceYoy(lastYear.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonReduce().subtract(lastYear).multiply(BigDecimal.valueOf(100)).divide(lastYear, 2,
                        RoundingMode.HALF_UP));

        // 获取折算煤和等效树因子
        CarbonDataConfigurationDO config = carbonDataConfigurationMapper.selectOne(Wrappers.<CarbonDataConfigurationDO>lambdaQuery()
                .eq(CarbonDataConfigurationDO::getType, Integer.valueOf(EnergyDeviceTypeEnum.ELECTRICITY.getValue()))
                .eq(CarbonDataConfigurationDO::getStatus, UseStateEnum.USE.ordinal()));

        // 碳折算煤模块
        vo.setCarbonReduceCoal(vo.getCarbonReduce().multiply(Optional.ofNullable(config).map(CarbonDataConfigurationDO::getStandardCoal)
                .map(Double::valueOf).map(BigDecimal::valueOf).orElse(BigDecimal.ZERO)).setScale(2, RoundingMode.HALF_UP));

        BigDecimal lastMonthCoal = lastMonth.multiply(Optional.ofNullable(config).map(CarbonDataConfigurationDO::getStandardCoal)
                .map(Double::valueOf).map(BigDecimal::valueOf).orElse(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP));
        vo.setCarbonReduceCoalMonthQoq(lastMonthCoal);

        BigDecimal lastYearCoal = lastYear.multiply(Optional.ofNullable(config).map(CarbonDataConfigurationDO::getStandardCoal)
                .map(Double::valueOf).map(BigDecimal::valueOf).orElse(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP));
        vo.setCarbonReduceCoalYearYoy(lastYearCoal);

        vo.setCarbonReduceCoalQoq(lastMonthCoal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonReduceCoal().subtract(lastMonthCoal).multiply(BigDecimal.valueOf(100)).divide(lastMonthCoal, 2,
                        RoundingMode.HALF_UP));

        vo.setCarbonReduceCoalYoy(lastYearCoal.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonReduceCoal().subtract(lastYearCoal).multiply(BigDecimal.valueOf(100)).divide(lastYearCoal, 2,
                        RoundingMode.HALF_UP));

        // 碳等效树模块
        vo.setCarbonReduceTree(vo.getCarbonReduce().divide(CarbonTreeCompute.monthTree(), 2, RoundingMode.HALF_UP));

        BigDecimal lastMonthTree = lastMonth.divide(CarbonTreeCompute.monthTree(), 2, RoundingMode.HALF_UP);
        vo.setCarbonReduceTreeMonthQoq(lastMonthTree);

        BigDecimal lastYearTree = lastYear.divide(CarbonTreeCompute.monthTree(), 2, RoundingMode.HALF_UP);
        vo.setCarbonReduceTreeYearYoy(lastYearTree);

        vo.setCarbonReduceTreeQoq(lastMonthTree.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonReduceTree().subtract(lastMonthTree).multiply(BigDecimal.valueOf(100)).divide(lastMonthTree, 2,
                        RoundingMode.HALF_UP));

        vo.setCarbonReduceTreeYoy(lastYearTree.compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO :
                vo.getCarbonReduceTree().subtract(lastYearTree).multiply(BigDecimal.valueOf(100)).divide(lastYearTree, 2,
                        RoundingMode.HALF_UP));

        return vo;
    }

    @Override
    public CarbonLetOutQuantityCountVO countCarbonLetOutQuantity() {
        CarbonLetOutQuantityCountVO vo = new CarbonLetOutQuantityCountVO();
        // 本年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        vo.setCarbonLetOut(carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setCarbonTarget(carbonTargetMapper.selectList(Wrappers.<CarbonTargetDO>lambdaQuery()
                .between(CarbonTargetDO::getTargetYears, startTime, endTime)).stream()
                .map(CarbonTargetDO::getThisTargetCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setExpend(vo.getCarbonTarget().compareTo(BigDecimal.ZERO) <= 0 ? BigDecimal.ZERO
                : vo.getCarbonLetOut().multiply(BigDecimal.valueOf(100)).divide(vo.getCarbonTarget(), 2, RoundingMode.HALF_UP));
        return vo;
    }

    @Override
    public CarbonReduceQuantityCountVO countReduceQuantity() {
        CarbonReduceQuantityCountVO vo = new CarbonReduceQuantityCountVO();

        vo.setGreenElectricity(carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()))).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setCharging(carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                                Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

        vo.setReduceTotal(vo.getCharging().add(vo.getGreenElectricity()));
        return vo;
    }

    @Override
    public CarbonLetOutDistributeVO countReduceDistribute(CarbonLetOutCountVO vo) {
        CarbonLetOutDistributeVO result = new CarbonLetOutDistributeVO();
        // 当前时间
        DateTime startTime;
        DateTime endTime;
        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            startTime = DateUtil.beginOfYear(new Date());
            endTime = DateUtil.endOfYear(new Date());
        }else {
            // 本月
            startTime = DateUtil.beginOfMonth(new Date());
            endTime = DateUtil.endOfMonth(new Date());
        }

        result.setGreenElectricity(carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType, Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()))
                        .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

        result.setCharging(carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                        .eq(CarbonNeutralizeElectricityDO::getNeutralizeTradingType, Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))
                        .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime)).stream()
                .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));
        return result;
    }

    @Override
    public CarbonReduceTendencyCountVO countReduceTendency(CarbonReduceTendencyReqVO reqVo) {
        CarbonReduceTendencyCountVO vo =new CarbonReduceTendencyCountVO();

        List<String> timeList = new ArrayList<>();
        List<BigDecimal> thisYearList = new ArrayList<>();
        List<BigDecimal> lastYearList = new ArrayList<>();
        if(DateTypeEnum.YEAR.getValue().equals(reqVo.getDateType())){
            // 本年
            countReduceTendencyByYear(timeList, thisYearList, lastYearList, reqVo.getNeutralizeTradingType());
        }else {
            // 本月
            countReduceTendencyByMonth(timeList, thisYearList, lastYearList, reqVo.getNeutralizeTradingType());
        }
        vo.setTimeList(timeList);
        vo.setThisYearList(thisYearList);
        vo.setLastYearList(lastYearList);
        return vo;
    }

    /**
     * 统计本月的减排趋势
     * @param timeList 时间维度
     * @param thisYearList 今年
     * @param lastYearList 去年
     * @param neutralizeTradingType 碳中和类型
     */
    private void countReduceTendencyByMonth(List<String> timeList, List<BigDecimal> thisYearList, List<BigDecimal> lastYearList,
                                           Integer neutralizeTradingType){
        // 当前月
        DateTime startTime = DateUtil.beginOfMonth(new Date());
        DateTime endTime = DateUtil.endOfMonth(new Date());
        List<CarbonNeutralizeElectricityDO> list = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                .in(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()),
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))
                .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime));

        // 上月
        DateTime lastStartTime = DateUtil.offsetMonth(startTime, -1);
        DateTime lastEndTime = DateUtil.offsetMonth(endTime, -1);
        List<CarbonNeutralizeElectricityDO> lastList = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                .in(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()),
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))
                .between(CarbonNeutralizeElectricityDO::getCountTime, lastStartTime, lastEndTime));

        do {
            LocalDateTime dayStartTime = DateUtil.beginOfDay(startTime).toLocalDateTime();
            LocalDateTime dayEndTime = DateUtil.endOfDay(startTime).toLocalDateTime();
            timeList.add(DateUtil.format(dayStartTime, "d"));

            LocalDateTime lastDayStartTime = DateUtil.beginOfDay(lastStartTime).toLocalDateTime();
            LocalDateTime lastDayEndTime = DateUtil.endOfDay(lastStartTime).toLocalDateTime();

            if(Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()).equals(neutralizeTradingType)){
                // 绿电
                thisYearList.add(list.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> dayStartTime.compareTo(e.getCountTime()) <= 0
                                && dayEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

                lastYearList.add(lastList.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> lastDayStartTime.compareTo(e.getCountTime()) <= 0
                                && lastDayEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));
            }else {
                // 充电
                thisYearList.add(list.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> dayStartTime.compareTo(e.getCountTime()) <= 0
                                && dayEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

                lastYearList.add(lastList.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> lastDayStartTime.compareTo(e.getCountTime()) <= 0
                                && lastDayEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            // 加一天
            startTime = DateUtil.offsetDay(startTime, 1);
            lastStartTime = DateUtil.offsetDay(lastStartTime, 1);
        } while (startTime.compareTo(DateUtil.endOfDay(endTime)) <= 0);
    }

    /**
     * 统计本年的减排趋势
     * @param timeList 时间维度
     * @param thisYearList 今年
     * @param lastYearList 去年
     * @param neutralizeTradingType 碳中和类型
     */
    private void countReduceTendencyByYear(List<String> timeList, List<BigDecimal> thisYearList, List<BigDecimal> lastYearList,
                                           Integer neutralizeTradingType){
        // 今年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());
        List<CarbonNeutralizeElectricityDO> list = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                .in(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()),
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))
                .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime));

        // 去年
        DateTime lastStartTime = DateUtil.offset(startTime, DateField.YEAR, -1);
        DateTime lastEndTime = DateUtil.offset(endTime, DateField.YEAR, -1);
        List<CarbonNeutralizeElectricityDO> lastList = carbonNeutralizeElectricityMapper.selectList(Wrappers.<CarbonNeutralizeElectricityDO>lambdaQuery()
                .in(CarbonNeutralizeElectricityDO::getNeutralizeTradingType,
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()),
                        Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue()))
                .between(CarbonNeutralizeElectricityDO::getCountTime, lastStartTime, lastEndTime));

        do {
            LocalDateTime monthStartTime = DateUtil.beginOfMonth(startTime).toLocalDateTime();
            LocalDateTime monthEndTime = DateUtil.endOfMonth(startTime).toLocalDateTime();
            timeList.add(DateUtil.format(monthStartTime, "M"));

            LocalDateTime lastMonthStartTime = DateUtil.beginOfMonth(lastStartTime).toLocalDateTime();
            LocalDateTime lastMonthEndTime = DateUtil.endOfMonth(lastStartTime).toLocalDateTime();

            if(Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue()).equals(neutralizeTradingType)){
                // 绿电
                thisYearList.add(list.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> monthStartTime.compareTo(e.getCountTime()) <= 0
                                && monthEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

                lastYearList.add(lastList.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_5.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> lastMonthStartTime.compareTo(e.getCountTime()) <= 0
                                && lastMonthEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));
            }else {
                // 充电
                thisYearList.add(list.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> monthStartTime.compareTo(e.getCountTime()) <= 0
                                && monthEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

                lastYearList.add(lastList.stream().filter(e -> Integer.valueOf(CarbonNeutralizeTypeEnum.CARBON_6.getValue())
                                .equals(e.getNeutralizeTradingType()))
                        .filter(e -> lastMonthStartTime.compareTo(e.getCountTime()) <= 0
                                && lastMonthEndTime.compareTo(e.getCountTime()) >= 0)
                        .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            // 加一个月
            startTime = DateUtil.offsetMonth(startTime, 1);
            lastStartTime = DateUtil.offsetMonth(lastStartTime, 1);
        } while (startTime.compareTo(DateUtil.endOfMonth(endTime)) <= 0);
    }

    @Override
    public CarbonReduceTendencyCountVO countLetOutTendency(CarbonLetOutCountVO vo) {
        CarbonReduceTendencyCountVO result = new CarbonReduceTendencyCountVO();
        List<String> timeList = new ArrayList<>();
        List<BigDecimal> thisYearList = new ArrayList<>();

        if(DateTypeEnum.YEAR.getValue().equals(vo.getDateType())){
            // 本年
            countLetOutTendencyByYear(timeList, thisYearList);
        }else {
            // 本月
            countLetOutTendencyByMonth(timeList, thisYearList);
        }
        result.setTimeList(timeList);
        result.setThisYearList(thisYearList);
        return result;
    }

    /**
     * 统计本月的排放趋势
     * @param timeList 时间维度
     * @param thisYearList 今月
     */
    private void countLetOutTendencyByMonth(List<String> timeList, List<BigDecimal> thisYearList){
        // 今年
        DateTime startTime = DateUtil.beginOfMonth(new Date());
        DateTime endTime = DateUtil.endOfMonth(new Date());

        List<CarbonLetOutDO> list = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        do {
            LocalDateTime dayStartTime = DateUtil.beginOfDay(startTime).toLocalDateTime();
            LocalDateTime dayEndTime = DateUtil.endOfDay(startTime).toLocalDateTime();
            timeList.add(DateUtil.format(dayStartTime, "d"));

            thisYearList.add(list.stream().filter(e -> dayStartTime.compareTo(e.getCountTime()) <= 0
                            && dayEndTime.compareTo(e.getCountTime()) >= 0)
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

            // 加一天
            startTime = DateUtil.offsetDay(startTime, 1);
        } while (startTime.compareTo(DateUtil.endOfDay(endTime)) <= 0);
    }

    /**
     * 统计本年的排放趋势
     * @param timeList 时间维度
     * @param thisYearList 今年
     */
    private void countLetOutTendencyByYear(List<String> timeList, List<BigDecimal> thisYearList){
        // 今年
        DateTime startTime = DateUtil.beginOfYear(new Date());
        DateTime endTime = DateUtil.endOfYear(new Date());

        List<CarbonLetOutDO> list = carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                .between(CarbonLetOutDO::getCountTime, startTime, endTime));
        do {
            LocalDateTime monthStartTime = DateUtil.beginOfMonth(startTime).toLocalDateTime();
            LocalDateTime monthEndTime = DateUtil.endOfMonth(startTime).toLocalDateTime();
            timeList.add(DateUtil.format(monthStartTime, "M"));

            thisYearList.add(list.stream().filter(e -> monthStartTime.compareTo(e.getCountTime()) <= 0
                            && monthEndTime.compareTo(e.getCountTime()) >= 0)
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

            // 加一个月
            startTime = DateUtil.offsetMonth(startTime, 1);
        } while (startTime.compareTo(DateUtil.endOfMonth(endTime)) <= 0);
    }
}
