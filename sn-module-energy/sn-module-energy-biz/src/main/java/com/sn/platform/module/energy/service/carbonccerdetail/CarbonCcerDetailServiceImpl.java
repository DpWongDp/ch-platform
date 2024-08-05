package com.sn.platform.module.energy.service.carbonccerdetail;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonccerdetail.vo.CarbonCcerDetailUpdateReqVO;
import com.sn.platform.module.energy.convert.carbonccerdetail.CarbonCcerDetailConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonccerdetail.CarbonCcerDetailDO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralizeccer.CarbonNeutralizeCcerDO;
import com.sn.platform.module.energy.dal.mysql.carbonccerdetail.CarbonCcerDetailMapper;
import com.sn.platform.module.energy.dal.mysql.carbonneutralizeccer.CarbonNeutralizeCcerMapper;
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
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_CCER_DETAIL_NOT_EXISTS;

/**
 * 碳中和CCER明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonCcerDetailServiceImpl implements CarbonCcerDetailService {

    @Resource
    private CarbonCcerDetailMapper carbonCcerDetailMapper;
    @Resource
    private CarbonNeutralizeCcerMapper carbonNeutralizeCcerMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCarbonCcerDetail(CarbonCcerDetailCreateReqVO createReqVO) {
        // 插入
        CarbonCcerDetailDO carbonCcerDetail = CarbonCcerDetailConvert.INSTANCE.convert(createReqVO);
        carbonCcerDetailMapper.insert(carbonCcerDetail);

        // 新增的同时进行总量计算到项目中
        CarbonNeutralizeCcerDO project = carbonNeutralizeCcerMapper.selectById(carbonCcerDetail.getProjectId());
        if(ObjectUtil.isNotEmpty(project)){
            project.setCarbonTotal(project.getCarbonTotal().add(carbonCcerDetail.getCarbon()));
            carbonNeutralizeCcerMapper.updateById(project);
        }

        // 返回
        return carbonCcerDetail.getId();
    }

    @Override
    public void updateCarbonCcerDetail(CarbonCcerDetailUpdateReqVO updateReqVO) {
        // 校验存在
        validateCarbonCcerDetailExists(updateReqVO.getId());
        // 更新
        CarbonCcerDetailDO updateObj = CarbonCcerDetailConvert.INSTANCE.convert(updateReqVO);
        carbonCcerDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonCcerDetail(Long id) {
        // 校验存在
        validateCarbonCcerDetailExists(id);
        // 删除
        carbonCcerDetailMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonCcerDetailDO validateCarbonCcerDetailExists(Long id) {
        CarbonCcerDetailDO result = carbonCcerDetailMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_CCER_DETAIL_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonCcerDetail(Set<Long> ids) {
        // 校验存在
        validateCarbonCcerDetailExists(ids);
        // 删除
        carbonCcerDetailMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonCcerDetailDO> validateCarbonCcerDetailExists(Set<Long> ids) {
        List<CarbonCcerDetailDO> resultList = carbonCcerDetailMapper
            .selectList(CarbonCcerDetailDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonCcerDetailDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_CCER_DETAIL_NOT_EXISTS.getCode(),
            CARBON_CCER_DETAIL_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonCcerDetailDO getCarbonCcerDetail(Long id) {
        return carbonCcerDetailMapper.selectById(id);
    }

    @Override
    public List<CarbonCcerDetailDO> getCarbonCcerDetailList(Collection<Long> ids) {
        return carbonCcerDetailMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonCcerDetailDO> getCarbonCcerDetailPage(CarbonCcerDetailPageReqVO pageReqVO) {
        return carbonCcerDetailMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonCcerDetailDO> getCarbonCcerDetailList(CarbonCcerDetailExportReqVO exportReqVO) {
        return carbonCcerDetailMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonCcerDetailDO> getAllCarbonCcerDetailList() {
        return carbonCcerDetailMapper.selectList(new CarbonCcerDetailExportReqVO());
    }

}
