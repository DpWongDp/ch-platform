package com.sn.platform.module.energy.service.unitprice;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.nacos.shaded.com.google.common.collect.Lists;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceCreateReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceExportReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPricePageReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceUpdateReqVO;
import com.sn.platform.module.energy.convert.unitprice.UnitPriceConvert;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import com.sn.platform.module.energy.dal.mysql.unitprice.UnitPriceMapper;
import com.sn.platform.module.energy.enums.EnergyUnitPriceTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.*;

/**
 * 能源单价配置 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
public class UnitPriceServiceImpl implements UnitPriceService {

    @Resource
    private UnitPriceMapper unitPriceMapper;

    @Override
    public Long createUnitPrice(UnitPriceCreateReqVO createReqVO) {
        // 插入
        UnitPriceDO unitPrice = UnitPriceConvert.INSTANCE.convert(createReqVO);
        
        // 检查时间区间是否合法
        validateUnitPriceIllegal(unitPrice);
        
        unitPriceMapper.insert(unitPrice);
        // 返回
        return unitPrice.getId();
    }

    @Override
    public void updateUnitPrice(UnitPriceUpdateReqVO updateReqVO) {
        // 校验存在
        UnitPriceDO unitPriceDO = validateUnitPriceExists(updateReqVO.getId());
        
        // 检查时间区间是否合法
        validateUnitPriceIllegal(unitPriceDO, true);
        
        // 更新
        UnitPriceDO updateObj = UnitPriceConvert.INSTANCE.convert(updateReqVO);
        unitPriceMapper.updateById(updateObj);
    }

    @Override
    public void deleteUnitPrice(Long id) {
        // 校验存在
        validateUnitPriceExists(id);
        // 删除
        unitPriceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private UnitPriceDO validateUnitPriceExists(Long id) {
        UnitPriceDO result = unitPriceMapper.selectById(id);
        if (result == null) {
            throw exception(UNIT_PRICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchUnitPrice(Set<Long> ids) {
        // 校验存在
        validateUnitPriceExists(ids);
        // 删除
        unitPriceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<UnitPriceDO> validateUnitPriceExists(Set<Long> ids) {
        List<UnitPriceDO> resultList = unitPriceMapper
                .selectList(UnitPriceDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(UnitPriceDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    UNIT_PRICE_NOT_EXISTS.getCode(),
                    UNIT_PRICE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public UnitPriceDO getUnitPrice(Long id) {
        return unitPriceMapper.selectById(id);
    }

    @Override
    public List<UnitPriceDO> getUnitPriceList(Collection<Long> ids) {
        return unitPriceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<UnitPriceDO> getUnitPricePage(UnitPricePageReqVO pageReqVO) {
        return unitPriceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<UnitPriceDO> getUnitPriceList(UnitPriceExportReqVO exportReqVO) {
        return unitPriceMapper.selectList(exportReqVO);
    }

    @Override
    public List<UnitPriceDO> getAllUnitPriceList() {
        return unitPriceMapper.selectList(new UnitPriceExportReqVO());
    }
    
    @Override
    public BaseMapperX<UnitPriceDO> getBaseMapper() {
        return unitPriceMapper;
    }
    
    @Override
    public UnitPriceDO getEffectUnitPrice(LocalDateTime localDateTime, Integer energyType) {
        return unitPriceMapper.selectEffectUnitPrice(localDateTime, energyType);
    }
    
    @Override
    public List<UnitPriceDO> getEffectUnitPriceByType(Integer energyType) {
        return unitPriceMapper.selectList(
                Wrappers.lambdaQuery(UnitPriceDO.class)
                        .eq(UnitPriceDO::getEnergyType, energyType)
                        .eq(UnitPriceDO::getEnabled, 1)
        );
    }
    
    @Override
    public List<UnitPriceDO> getElectricEffectUnitPrice() {
        return unitPriceMapper.selectList(
                Wrappers.lambdaQuery(UnitPriceDO.class)
                        .eq(UnitPriceDO::getEnergyType, EnergyUnitPriceTypeEnum.electric.getType())
                        .eq(UnitPriceDO::getEnabled, 1)
                        .in(UnitPriceDO::getName, Lists.newArrayList("峰电", "谷电", "平电"))
        );
    }
    
    @Override
    public List<UnitPriceDO> getElectricPeakEffectUnitPrice() {
        return unitPriceMapper.selectList(
                Wrappers.lambdaQuery(UnitPriceDO.class)
                        .eq(UnitPriceDO::getEnergyType, EnergyUnitPriceTypeEnum.electric.getType())
                        .eq(UnitPriceDO::getEnabled, 1)
                        .eq(UnitPriceDO::getName, "峰电")
        );
    }
    
    @Override
    public List<UnitPriceDO> getElectricValleyEffectUnitPrice() {
        return unitPriceMapper.selectList(
                Wrappers.lambdaQuery(UnitPriceDO.class)
                        .eq(UnitPriceDO::getEnergyType, EnergyUnitPriceTypeEnum.electric.getType())
                        .eq(UnitPriceDO::getEnabled, 1)
                        .eq(UnitPriceDO::getName, "谷电")
        );
    }
    
    @Override
    public List<UnitPriceDO> getElectricFlatEffectUnitPrice() {
        return unitPriceMapper.selectList(
                Wrappers.lambdaQuery(UnitPriceDO.class)
                        .eq(UnitPriceDO::getEnergyType, EnergyUnitPriceTypeEnum.electric.getType())
                        .eq(UnitPriceDO::getEnabled, 1)
                        .eq(UnitPriceDO::getName, "平电")
        );
    }
    
    /**
     * 规则合法性检测
     * 适用时间，同一个能源名称，不能有交集（除了尖电，因为峰电包含尖电，尖电可以和峰电重合）
     */
    private void validateUnitPriceIllegal(UnitPriceDO unitPriceDO) {
        validateUnitPriceIllegal(unitPriceDO, false);
    }
    
    
    /**
     * 规则合法性检测
     * 适用时间，同一个能源名称，不能有交集（除了尖电，因为峰电包含尖电，尖电可以和峰电重合）
     * @param unitPriceDO 单价
     * @param isUpdate 是否为更新
     */
    private void validateUnitPriceIllegal(UnitPriceDO unitPriceDO, boolean isUpdate) {
        if (ObjectUtil.isNull(unitPriceDO)) {
            throw exception(UNIT_PRICE_ILLEGAL);
        }
        String ignoredName = "尖电";
        if (EnergyUnitPriceTypeEnum.electric.getType().equals(unitPriceDO.getEnergyType())
                && ignoredName.equals(unitPriceDO.getName())) {
            return;
        }
        // 判断是否存在重复区间
        List<UnitPriceDO> unitPriceDOS = unitPriceMapper.selectList(
                Wrappers.<UnitPriceDO>lambdaQuery()
                        .eq(UnitPriceDO::getName, unitPriceDO.getName())
                        .eq(UnitPriceDO::getEnergyType, unitPriceDO.getEnergyType())
                        .ne(isUpdate, UnitPriceDO::getId, unitPriceDO.getId())
                        // 未启用的数据不用计算规则
                        .eq(UnitPriceDO::getEnabled, 1));
        // 获取所有时间列表的时间
        List<LocalDateTime[]> unitPriceDOList = unitPriceDOS.stream()
                .map(up -> new LocalDateTime[]{parseDate2LocalDateTime(up.getStartDate()),
                        parseDate2LocalDateTime(up.getEndDate())})
                .collect(Collectors.toList());
        // 添加当前对象时间到所有时间列表中
        unitPriceDOList.add(new LocalDateTime[]{parseDate2LocalDateTime(unitPriceDO.getStartDate()),
                parseDate2LocalDateTime(unitPriceDO.getEndDate())});
        if (hasOverlap(unitPriceDOList.toArray(new LocalDateTime[0][0]))) {
            log.warn("当前名称({})存在重复区间: [{}, {}]", unitPriceDO.getName(),
                    DateUtil.format(unitPriceDO.getStartDate(), DateUtils.FORMAT_HOUR_MINUTE_SECOND),
                    DateUtil.format(unitPriceDO.getStartDate(), DateUtils.FORMAT_HOUR_MINUTE_SECOND));
            throw exception(UNIT_PRICE_TIME_ILLEGAL);
        }
    }
    
    /**
     * 将 <code>java.util.Date</code> 时分秒部分转换成 <code>java.time.LocalDateTime</code>
     * @param date java.util.Date
     * @return java.time.LocalDateTime
     */
    private LocalDateTime parseDate2LocalDateTime(Date date) {
        if (ObjectUtil.isNull(date)) {
            throw exception(UNIT_PRICE_ILLEGAL);
        }
        return LocalDateTime.of(LocalDate.now(), parseDate2LocalTime(date));
    }
    
    /**
     * 将 <code>java.util.Date</code> 时分秒部分转换成 <code>java.time.LocalTime</code>
     * @param date java.util.Date
     * @return java.time.LocalTime
     */
    private static LocalTime parseDate2LocalTime(Date date) {
        return LocalDateTimeUtil.of(date).toLocalTime();
    }

    /**
     * 是否有重叠时间
     * @param intervals 时间区间数组，每个元素是 [start, end]
     * @return 有重叠 -> true, 没有重叠 -> false
     */
    private Boolean hasOverlap(LocalDateTime[][] intervals) {
        if (intervals == null || intervals.length < 2) {
            return false;
        }

        // 按开始时间排序
        Arrays.sort(intervals, Comparator.comparing(interval -> interval[0]));

        for (int i = 1; i < intervals.length; i++) {
            LocalDateTime[] prev = intervals[i - 1];
            LocalDateTime[] curr = intervals[i];

            // 前一个区间的结束时间 > 当前区间的开始时间，说明有重叠
            if (prev[1].isAfter(curr[0])) {
                return true;
            }
        }
        return false;
    }
    
}
