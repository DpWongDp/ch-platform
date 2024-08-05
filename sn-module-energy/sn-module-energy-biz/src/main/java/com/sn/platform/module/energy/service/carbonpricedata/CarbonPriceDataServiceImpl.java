package com.sn.platform.module.energy.service.carbonpricedata;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonpricedata.vo.CarbonPriceDataUpdateReqVO;
import com.sn.platform.module.energy.convert.carbonpricedata.CarbonPriceDataConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import com.sn.platform.module.energy.dal.mysql.carbonpricedata.CarbonPriceDataMapper;
import com.sn.platform.module.energy.enums.carbonpricedata.UseStateEnum;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_PRICE_DATA_NOT_EXISTS;

/**
 * 碳定价数据 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonPriceDataServiceImpl implements CarbonPriceDataService {

    @Resource
    private CarbonPriceDataMapper carbonPriceDataMapper;

    @Override
    public Long createCarbonPriceData(CarbonPriceDataCreateReqVO createReqVO) {
        // 如果当前是启用则将其他进行禁用
        if(UseStateEnum.USE.ordinal() == createReqVO.getUseState()){
            List<CarbonPriceDataDO> useList = carbonPriceDataMapper.selectList(Wrappers.<CarbonPriceDataDO>lambdaQuery()
                    .eq(CarbonPriceDataDO::getUseState, createReqVO.getUseState()));
            useList.forEach(l -> l.setUseState((byte) UseStateEnum.UNUSED.ordinal()));
            if(useList.size() >0){
                carbonPriceDataMapper.updateBatch(useList);
            }
        }
        // 插入
        CarbonPriceDataDO carbonPriceData = CarbonPriceDataConvert.INSTANCE.convert(createReqVO);
        carbonPriceDataMapper.insert(carbonPriceData);
        // 返回
        return carbonPriceData.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCarbonPriceData(CarbonPriceDataUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonPriceDataExists(updateReqVO.getId());
        // 如果当前是启用则将其他进行禁用
        if(UseStateEnum.USE.ordinal() == updateReqVO.getUseState()){
            List<CarbonPriceDataDO> useList = carbonPriceDataMapper.selectList(Wrappers.<CarbonPriceDataDO>lambdaQuery()
                    .eq(CarbonPriceDataDO::getUseState, updateReqVO.getUseState()));
            useList.forEach(l -> l.setUseState((byte) UseStateEnum.UNUSED.ordinal()));
            if(useList.size() >0){
                carbonPriceDataMapper.updateBatch(useList);
            }
        }
        // 更新
        CarbonPriceDataDO updateObj = CarbonPriceDataConvert.INSTANCE.convert(updateReqVO);
        carbonPriceDataMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonPriceData(Long id) {
        // 校验存在
        validateCarbonPriceDataExists(id);
        // 删除
        carbonPriceDataMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonPriceDataDO validateCarbonPriceDataExists(Long id) {
        CarbonPriceDataDO result = carbonPriceDataMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_PRICE_DATA_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonPriceData(Set<Long> ids) {
        // 校验存在
        validateCarbonPriceDataExists(ids);
        // 删除
        carbonPriceDataMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonPriceDataDO> validateCarbonPriceDataExists(Set<Long> ids) {
        List<CarbonPriceDataDO> resultList = carbonPriceDataMapper
            .selectList(CarbonPriceDataDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonPriceDataDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_PRICE_DATA_NOT_EXISTS.getCode(),
            CARBON_PRICE_DATA_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonPriceDataDO getCarbonPriceData(Long id) {
        return carbonPriceDataMapper.selectById(id);
    }

    @Override
    public List<CarbonPriceDataDO> getCarbonPriceDataList(Collection<Long> ids) {
        return carbonPriceDataMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonPriceDataDO> getCarbonPriceDataPage(CarbonPriceDataPageReqVO pageReqVO) {
        return carbonPriceDataMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonPriceDataDO> getCarbonPriceDataList(CarbonPriceDataExportReqVO exportReqVO) {
        return carbonPriceDataMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonPriceDataDO> getAllCarbonPriceDataList() {
        return carbonPriceDataMapper.selectList(new CarbonPriceDataExportReqVO());
    }

}
