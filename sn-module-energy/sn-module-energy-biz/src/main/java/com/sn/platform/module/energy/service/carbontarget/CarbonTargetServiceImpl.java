package com.sn.platform.module.energy.service.carbontarget;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbontarget.vo.CarbonTargetUpdateReqVO;
import com.sn.platform.module.energy.convert.carbontarget.CarbonTargetConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonletout.CarbonLetOutDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralize.CarbonNeutralizeDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeelectricity.CarbonNeutralizeElectricityDO;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import com.sn.platform.module.energy.dal.dataobject.carbontarget.CarbonTargetDO;
import com.sn.platform.module.energy.dal.dataobject.standard.StandardDO;
import com.sn.platform.module.energy.dal.mysql.carbonletout.CarbonLetOutMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralize.CarbonNeutralizeMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralizeelectricity.CarbonNeutralizeElectricityMapper;
import com.sn.platform.module.energy.dal.mysql.carbonquota.CarbonQuotaMapper;
import com.sn.platform.module.energy.dal.mysql.carbontarget.CarbonTargetMapper;
import com.sn.platform.module.energy.dal.mysql.standard.StandardMapper;
import com.sn.platform.module.energy.enums.carbonneutralize.BuyTypeEnum;
import com.sn.platform.module.energy.enums.carbonneutralize.CarbonNeutralizeTypeEnum;
import com.sn.platform.module.energy.enums.carbonpricedata.UseStateEnum;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_TARGET_NOT_EXISTS;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_THIS_YEARS_EXISTS;

/**
 * 碳目标管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonTargetServiceImpl implements CarbonTargetService {

    @Resource
    private CarbonTargetMapper carbonTargetMapper;
    @Resource
    private CarbonLetOutMapper carbonLetOutMapper;
    @Resource
    private StandardMapper standardMapper;
    @Resource
    private CarbonQuotaMapper carbonQuotaMapper;
    @Resource
    private CarbonNeutralizeMapper carbonNeutralizeMapper;
    @Resource
    private CarbonNeutralizeElectricityMapper carbonNeutralizeElectricityMapper;

    @Override
    public Long createCarbonTarget(CarbonTargetCreateReqVO createReqVO) {
        // 年份已存在则不给继续新增
        Long count = carbonTargetMapper.selectCount(Wrappers.<CarbonTargetDO>lambdaQuery()
                .between(CarbonTargetDO::getTargetYears, DateUtil.beginOfYear(
                                DateTime.from(createReqVO.getTargetYears().atZone(ZoneId.systemDefault()).toInstant())
                        ),
                        DateUtil.endOfYear(
                                DateTime.from(createReqVO.getTargetYears().atZone(ZoneId.systemDefault()).toInstant())
                        )));
        if (count > 0) {
            throw new ServiceException(CARBON_THIS_YEARS_EXISTS);
        }

        // 插入
        CarbonTargetDO carbonTarget = CarbonTargetConvert.INSTANCE.convert(createReqVO);
        carbonTargetMapper.insert(carbonTarget);
        // 返回
        return carbonTarget.getId();
    }

    @Override
    public void updateCarbonTarget(CarbonTargetUpdateReqVO updateReqVO) {
        DateTime targetYears = DateUtil.beginOfYear(
                DateTime.from(updateReqVO.getTargetYears().atZone(ZoneId.systemDefault()).toInstant())
        );
        // 校验存在
        CarbonTargetDO carbonTargetDO = validateCarbonTargetExists(updateReqVO.getId());
        DateTime saveYears = DateUtil.beginOfYear(
                DateTime.from(carbonTargetDO.getTargetYears().atZone(ZoneId.systemDefault()).toInstant())
        );
        if(targetYears.compareTo(saveYears) != 0){
            // 年份已存在则不给继续新增
            Long count = carbonTargetMapper.selectCount(Wrappers.<CarbonTargetDO>lambdaQuery()
                    .between(CarbonTargetDO::getTargetYears, DateUtil.beginOfYear(
                                    DateTime.from(updateReqVO.getTargetYears().atZone(ZoneId.systemDefault()).toInstant())
                            ),
                            DateUtil.endOfYear(
                                    DateTime.from(updateReqVO.getTargetYears().atZone(ZoneId.systemDefault()).toInstant())
                            )));
            if (count > 0) {
                throw new ServiceException(CARBON_THIS_YEARS_EXISTS);
            }
        }

        // 更新
        CarbonTargetDO updateObj = CarbonTargetConvert.INSTANCE.convert(updateReqVO);
        carbonTargetMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonTarget(Long id) {
        // 校验存在
        validateCarbonTargetExists(id);
        // 删除
        carbonTargetMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonTargetDO validateCarbonTargetExists(Long id) {
        CarbonTargetDO result = carbonTargetMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_TARGET_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonTarget(Set<Long> ids) {
        // 校验存在
        validateCarbonTargetExists(ids);
        // 删除
        carbonTargetMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonTargetDO> validateCarbonTargetExists(Set<Long> ids) {
        List<CarbonTargetDO> resultList = carbonTargetMapper
                .selectList(CarbonTargetDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(CarbonTargetDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    CARBON_TARGET_NOT_EXISTS.getCode(),
                    CARBON_TARGET_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonTargetDO getCarbonTarget(Long id, String year) {
        LambdaQueryWrapperX<CarbonTargetDO> wrapperX = new LambdaQueryWrapperX<CarbonTargetDO>()
                .eqIfPresent(CarbonTargetDO::getId, id);
        if(StrUtil.isNotEmpty(year)){
            wrapperX.and(e -> e.last("DATE_FORMAT(target_years, '%Y') = '" + year + "'"));
        }
        return carbonTargetMapper.selectOne(wrapperX);
    }

    @Override
    public List<CarbonTargetDO> getCarbonTargetList(Collection<Long> ids) {
        return carbonTargetMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonTargetDO> getCarbonTargetPage(CarbonTargetPageReqVO pageReqVO) {
        return carbonTargetMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonTargetDO> getCarbonTargetList(CarbonTargetExportReqVO exportReqVO) {
        return carbonTargetMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonTargetDO> getAllCarbonTargetList() {
        return carbonTargetMapper.selectList(new CarbonTargetExportReqVO());
    }

    @Override
    public void carbonLetOutTargetJob() {
        // 获取基础配置
        List<StandardDO> config = standardMapper.selectList(Wrappers.<StandardDO>lambdaQuery()
                .eq(StandardDO::getStatus, UseStateEnum.USE.ordinal()));

        // 因为不会有很多数据，可以每年的都进行汇总
        List<CarbonTargetDO> list = carbonTargetMapper.selectList();
        for(CarbonTargetDO li: list){
            // 统计年分
            Date targetYears = DateTime.from(li.getTargetYears().atZone(ZoneId.systemDefault()).toInstant());
            DateTime startTime = DateUtil.beginOfYear(targetYears);
            DateTime endTime = DateUtil.endOfYear(targetYears);

            li.setThisActualCarbon(carbonLetOutMapper.selectList(Wrappers.<CarbonLetOutDO>lambdaQuery()
                    .between(CarbonLetOutDO::getCountTime, startTime, endTime)).stream()
                    .map(CarbonLetOutDO::getThisCarbon).reduce(BigDecimal.ZERO, BigDecimal::add));

            li.setAreaCarbon(li.getThisActualCarbon().divide(BigDecimal.valueOf(config.stream()
                    .filter(f -> 4 == f.getStandardChildType())
                    .map(StandardDO::getStandardValue).findFirst().orElse(0.00)),
                    2,
                    RoundingMode.HALF_UP));

            li.setCapitaCarbon(li.getThisActualCarbon().divide(BigDecimal.valueOf(config.stream()
                            .filter(f -> 3 == f.getStandardChildType())
                            .map(StandardDO::getStandardValue).findFirst().orElse(0.00)),
                    2,
                    RoundingMode.HALF_UP));

            li.setThisReduceCarbon(carbonNeutralizeElectricityMapper.selectList(Wrappers
                    .<CarbonNeutralizeElectricityDO>lambdaQuery()
                    .between(CarbonNeutralizeElectricityDO::getCountTime, startTime, endTime)).stream()
                    .map(CarbonNeutralizeElectricityDO::getCarbonNum).reduce(BigDecimal.ZERO, BigDecimal::add));

            li.setThisTradingCarbon(carbonNeutralizeMapper.selectList(Wrappers.<CarbonNeutralizeDO>lambdaQuery()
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

            BigDecimal carbonBalance = Optional.of(carbonQuotaMapper
                    .selectOne(Wrappers.<CarbonQuotaDO>lambdaQuery().between(CarbonQuotaDO::getCountTime, startTime, endTime))
                    .getCarbon()).orElse(BigDecimal.ZERO);

            li.setThisProfitCarbon(carbonBalance.subtract(li.getThisActualCarbon()));

            carbonTargetMapper.updateById(li);
        }
    }
}
