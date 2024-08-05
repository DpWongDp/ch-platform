package com.sn.platform.module.energy.service.carbonneutralizeccer;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeccer.vo.CarbonNeutralizeCcerUpdateReqVO;
import com.sn.platform.module.energy.convert.carbonneutralizeccer.CarbonNeutralizeCcerConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer.CarbonNeutralizeCcerDO;
import com.sn.platform.module.energy.dal.mysql.carbonccerdetail.CarbonCcerDetailMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralizeccer.CarbonNeutralizeCcerMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_NEUTRALIZE_CCER_NOT_EXISTS;

/**
 * 碳中和CCER Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonNeutralizeCcerServiceImpl implements CarbonNeutralizeCcerService {

    @Resource
    private CarbonNeutralizeCcerMapper carbonNeutralizeCcerMapper;
    @Resource
    private CarbonCcerDetailMapper carbonCcerDetailMapper;

    @Override
    public Long createCarbonNeutralizeCcer(CarbonNeutralizeCcerCreateReqVO createReqVO) {
        // 插入
        CarbonNeutralizeCcerDO carbonNeutralizeCcer = CarbonNeutralizeCcerConvert.INSTANCE.convert(createReqVO);
        carbonNeutralizeCcerMapper.insert(carbonNeutralizeCcer);
        // 返回
        return carbonNeutralizeCcer.getId();
    }

    @Override
    public void updateCarbonNeutralizeCcer(CarbonNeutralizeCcerUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonNeutralizeCcerExists(updateReqVO.getId());
        // 更新
        CarbonNeutralizeCcerDO updateObj = CarbonNeutralizeCcerConvert.INSTANCE.convert(updateReqVO);
        carbonNeutralizeCcerMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonNeutralizeCcer(Long id) {
        // 校验存在
        validateCarbonNeutralizeCcerExists(id);
        // 删除
        carbonNeutralizeCcerMapper.deleteById(id);
        // 删除明细表数据
        carbonCcerDetailMapper.delete(Wrappers.<CarbonCcerDetailDO>lambdaQuery()
                .eq(CarbonCcerDetailDO::getProjectId, id));
    }

    @SuppressWarnings("ALL")
    private CarbonNeutralizeCcerDO validateCarbonNeutralizeCcerExists(Long id) {
        CarbonNeutralizeCcerDO result = carbonNeutralizeCcerMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_NEUTRALIZE_CCER_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonNeutralizeCcer(Set<Long> ids) {
        // 校验存在
        validateCarbonNeutralizeCcerExists(ids);
        // 删除
        carbonNeutralizeCcerMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonNeutralizeCcerDO> validateCarbonNeutralizeCcerExists(Set<Long> ids) {
        List<CarbonNeutralizeCcerDO> resultList = carbonNeutralizeCcerMapper
            .selectList(CarbonNeutralizeCcerDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonNeutralizeCcerDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_NEUTRALIZE_CCER_NOT_EXISTS.getCode(),
            CARBON_NEUTRALIZE_CCER_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonNeutralizeCcerDO getCarbonNeutralizeCcer(Long id) {
        return carbonNeutralizeCcerMapper.selectById(id);
    }

    @Override
    public List<CarbonNeutralizeCcerDO> getCarbonNeutralizeCcerList(Collection<Long> ids) {
        return carbonNeutralizeCcerMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonNeutralizeCcerDO> getCarbonNeutralizeCcerPage(CarbonNeutralizeCcerPageReqVO pageReqVO) {
        return carbonNeutralizeCcerMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonNeutralizeCcerDO> getCarbonNeutralizeCcerList(CarbonNeutralizeCcerExportReqVO exportReqVO) {
        return carbonNeutralizeCcerMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonNeutralizeCcerDO> getAllCarbonNeutralizeCcerList() {
        return carbonNeutralizeCcerMapper.selectList(new CarbonNeutralizeCcerExportReqVO());
    }

}
