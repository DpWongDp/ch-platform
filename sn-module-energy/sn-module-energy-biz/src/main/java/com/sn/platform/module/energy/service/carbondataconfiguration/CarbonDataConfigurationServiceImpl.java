package com.sn.platform.module.energy.service.carbondataconfiguration;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationUpdateReqVO;
import com.sn.platform.module.energy.convert.carbondataconfiguration.CarbonDataConfigurationConvert;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import com.sn.platform.module.energy.dal.mysql.carbondataconfiguration.CarbonDataConfigurationMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.*;
import java.time.temporal.TemporalAdjusters;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_DATA_CONFIGURATION_NOT_EXISTS;

/**
 * 碳数据配置关联 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class CarbonDataConfigurationServiceImpl implements CarbonDataConfigurationService {

    @Resource
    private CarbonDataConfigurationMapper carbonDataConfigurationMapper;

    @Override
    public Long createCarbonDataConfiguration(CarbonDataConfigurationCreateReqVO createReqVO) {
        // 插入
        CarbonDataConfigurationDO carbonDataConfiguration = CarbonDataConfigurationConvert.INSTANCE.convert(createReqVO);
        carbonDataConfigurationMapper.insert(carbonDataConfiguration);
        // 返回
        return carbonDataConfiguration.getId();
    }

    @Override
    public void updateCarbonDataConfiguration(CarbonDataConfigurationUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonDataConfigurationExists(updateReqVO.getId());
        // 更新
        CarbonDataConfigurationDO updateObj = CarbonDataConfigurationConvert.INSTANCE.convert(updateReqVO);
        carbonDataConfigurationMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonDataConfiguration(Long id) {
        // 校验存在
        validateCarbonDataConfigurationExists(id);
        // 删除
        carbonDataConfigurationMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonDataConfigurationDO validateCarbonDataConfigurationExists(Long id) {
        CarbonDataConfigurationDO result = carbonDataConfigurationMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_DATA_CONFIGURATION_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonDataConfiguration(Set<Long> ids) {
        // 校验存在
        validateCarbonDataConfigurationExists(ids);
        // 删除
        carbonDataConfigurationMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonDataConfigurationDO> validateCarbonDataConfigurationExists(Set<Long> ids) {
        List<CarbonDataConfigurationDO> resultList = carbonDataConfigurationMapper
            .selectList(CarbonDataConfigurationDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonDataConfigurationDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_DATA_CONFIGURATION_NOT_EXISTS.getCode(),
            CARBON_DATA_CONFIGURATION_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonDataConfigurationDO getCarbonDataConfiguration(Long id) {
        return carbonDataConfigurationMapper.selectById(id);
    }

    @Override
    public List<CarbonDataConfigurationDO> getCarbonDataConfigurationList(Collection<Long> ids) {
        return carbonDataConfigurationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonDataConfigurationDO> getCarbonDataConfigurationPage(CarbonDataConfigurationPageReqVO pageReqVO) {
        if (ObjectUtil.isNotEmpty(pageReqVO.getAppliyTime())){
            Date date = pageReqVO.getAppliyTime();
            Instant instant = date.toInstant();
            LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
            // 获取当前月第一天及最后一天
            LocalDateTime firstDayOfMonth = LocalDateTime.of(LocalDate.from(localDateTime.with(TemporalAdjusters.firstDayOfMonth())), LocalTime.MIN);
            LocalDateTime lastDayOfMonth = LocalDateTime.of(LocalDate.from(localDateTime.with(TemporalAdjusters.lastDayOfMonth())), LocalTime.MAX);
            pageReqVO.setStartTime(firstDayOfMonth);
            pageReqVO.setEndTime(lastDayOfMonth);
        }
        return carbonDataConfigurationMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonDataConfigurationDO> getCarbonDataConfigurationList(CarbonDataConfigurationExportReqVO exportReqVO) {
        return carbonDataConfigurationMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonDataConfigurationDO> getAllCarbonDataConfigurationList() {
        return carbonDataConfigurationMapper.selectList(new CarbonDataConfigurationExportReqVO());
    }

}
