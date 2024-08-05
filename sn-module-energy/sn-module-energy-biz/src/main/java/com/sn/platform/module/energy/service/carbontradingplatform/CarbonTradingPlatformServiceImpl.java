package com.sn.platform.module.energy.service.carbontradingplatform;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbontradingplatform.vo.CarbonTradingPlatformUpdateReqVO;
import com.sn.platform.module.energy.convert.carbontradingplatform.CarbonTradingPlatformConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonpricedata.CarbonPriceDataDO;
import com.sn.platform.module.energy.dal.dataobject.carbontradingplatform.CarbonTradingPlatformDO;
import com.sn.platform.module.energy.dal.mysql.carbonpricedata.CarbonPriceDataMapper;
import com.sn.platform.module.energy.dal.mysql.carbontradingplatform.CarbonTradingPlatformMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_TRADING_PLATFORM_BIND_NOT_DEL;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_TRADING_PLATFORM_NOT_EXISTS;

/**
 * 碳交易平台 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonTradingPlatformServiceImpl implements CarbonTradingPlatformService {

    @Resource
    private CarbonTradingPlatformMapper carbonTradingPlatformMapper;
    @Resource
    private CarbonPriceDataMapper carbonPriceDataMapper;

    @Override
    public Long createCarbonTradingPlatform(CarbonTradingPlatformCreateReqVO createReqVO) {
        // 插入
        CarbonTradingPlatformDO carbonTradingPlatform = CarbonTradingPlatformConvert.INSTANCE.convert(createReqVO);
        carbonTradingPlatformMapper.insert(carbonTradingPlatform);
        // 返回
        return carbonTradingPlatform.getId();
    }

    @Override
    public void updateCarbonTradingPlatform(CarbonTradingPlatformUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonTradingPlatformExists(updateReqVO.getId());
        // 更新
        CarbonTradingPlatformDO updateObj = CarbonTradingPlatformConvert.INSTANCE.convert(updateReqVO);
        carbonTradingPlatformMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonTradingPlatform(Long id) {
        // 校验存在
        validateCarbonTradingPlatformExists(id);
        // 检查是否关联了定价，关联了则不允许删除
        Long total = carbonPriceDataMapper.selectCount(Wrappers.<CarbonPriceDataDO>lambdaQuery()
                .eq(CarbonPriceDataDO::getTradingPlatformId, id));
        if(total > 0){
            throw exception(CARBON_TRADING_PLATFORM_BIND_NOT_DEL);
        }

        // 删除
        carbonTradingPlatformMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonTradingPlatformDO validateCarbonTradingPlatformExists(Long id) {
        CarbonTradingPlatformDO result = carbonTradingPlatformMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_TRADING_PLATFORM_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonTradingPlatform(Set<Long> ids) {
        // 校验存在
        validateCarbonTradingPlatformExists(ids);
        // 删除
        carbonTradingPlatformMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonTradingPlatformDO> validateCarbonTradingPlatformExists(Set<Long> ids) {
        List<CarbonTradingPlatformDO> resultList = carbonTradingPlatformMapper
            .selectList(CarbonTradingPlatformDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonTradingPlatformDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_TRADING_PLATFORM_NOT_EXISTS.getCode(),
            CARBON_TRADING_PLATFORM_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonTradingPlatformDO getCarbonTradingPlatform(Long id) {
        return carbonTradingPlatformMapper.selectById(id);
    }

    @Override
    public List<CarbonTradingPlatformDO> getCarbonTradingPlatformList(Collection<Long> ids) {
        return carbonTradingPlatformMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonTradingPlatformDO> getCarbonTradingPlatformPage(CarbonTradingPlatformPageReqVO pageReqVO) {
        return carbonTradingPlatformMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonTradingPlatformDO> getCarbonTradingPlatformList(CarbonTradingPlatformExportReqVO exportReqVO) {
        return carbonTradingPlatformMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonTradingPlatformDO> getAllCarbonTradingPlatformList() {
        return carbonTradingPlatformMapper.selectList(new CarbonTradingPlatformExportReqVO());
    }

}
