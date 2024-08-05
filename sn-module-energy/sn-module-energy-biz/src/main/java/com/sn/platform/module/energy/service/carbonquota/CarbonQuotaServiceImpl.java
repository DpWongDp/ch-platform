package com.sn.platform.module.energy.service.carbonquota;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbonquota.vo.CarbonQuotaUpdateReqVO;
import com.sn.platform.module.energy.convert.carbonquota.CarbonQuotaConvert;
import com.sn.platform.module.energy.dal.dataobject.carbonquota.CarbonQuotaDO;
import com.sn.platform.module.energy.dal.mysql.carbonquota.CarbonQuotaMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.ZoneId;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_COUNT_TIME_EXISTS;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.CARBON_QUOTA_NOT_EXISTS;

/**
 * 碳配额 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class CarbonQuotaServiceImpl implements CarbonQuotaService {

    @Resource
    private CarbonQuotaMapper carbonQuotaMapper;

    @Override
    public Long createCarbonQuota(CarbonQuotaCreateReqVO createReqVO) {
        // 年份校验
        Long count = carbonQuotaMapper.selectCount(Wrappers.<CarbonQuotaDO>lambdaQuery()
                .and(e -> e.last("DATE_FORMAT(count_time, '%Y-%m') = '"
                        + LocalDateTimeUtil.format(createReqVO.getCountTime(), "yyyy-MM") + "'")));
        if(count > 0){
            throw exception(CARBON_COUNT_TIME_EXISTS);
        }
        // 插入
        CarbonQuotaDO carbonQuota = CarbonQuotaConvert.INSTANCE.convert(createReqVO);
        carbonQuotaMapper.insert(carbonQuota);
        // 返回
        return carbonQuota.getId();
    }

    @Override
    public void updateCarbonQuota(CarbonQuotaUpdateReqVO updateReqVO) {
        // 校验存在
        CarbonQuotaDO carbonQuotaDO = validateCarbonQuotaExists(updateReqVO.getId());
        DateTime thisTime = DateUtil.beginOfYear(
                DateTime.from(updateReqVO.getCountTime().atZone(ZoneId.systemDefault()).toInstant())
        );
        DateTime saveTime = DateUtil.beginOfYear(
                DateTime.from(carbonQuotaDO.getCountTime().atZone(ZoneId.systemDefault()).toInstant())
        );
        if(thisTime.compareTo(saveTime) != 0){
            // 年份校验
            Long count = carbonQuotaMapper.selectCount(Wrappers.<CarbonQuotaDO>lambdaQuery()
                    .and(e -> e.last("DATE_FORMAT(count_time, '%Y-%m') = '"
                            + LocalDateTimeUtil.format(updateReqVO.getCountTime(), "yyyy-MM") + "'")));
            if(count > 0){
                throw exception(CARBON_COUNT_TIME_EXISTS);
            }
        }

        // 更新
        CarbonQuotaDO updateObj = CarbonQuotaConvert.INSTANCE.convert(updateReqVO);
        carbonQuotaMapper.updateById(updateObj);
    }

    @Override
    public void deleteCarbonQuota(Long id) {
        // 校验存在
        validateCarbonQuotaExists(id);
        // 删除
        carbonQuotaMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private CarbonQuotaDO validateCarbonQuotaExists(Long id) {
        CarbonQuotaDO result = carbonQuotaMapper.selectById(id);
        if (result == null) {
            throw exception(CARBON_QUOTA_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchCarbonQuota(Set<Long> ids) {
        // 校验存在
        validateCarbonQuotaExists(ids);
        // 删除
        carbonQuotaMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<CarbonQuotaDO> validateCarbonQuotaExists(Set<Long> ids) {
        List<CarbonQuotaDO> resultList = carbonQuotaMapper
            .selectList(CarbonQuotaDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(CarbonQuotaDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            CARBON_QUOTA_NOT_EXISTS.getCode(),
            CARBON_QUOTA_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public CarbonQuotaDO getCarbonQuota(Long id) {
        return carbonQuotaMapper.selectById(id);
    }

    @Override
    public List<CarbonQuotaDO> getCarbonQuotaList(Collection<Long> ids) {
        return carbonQuotaMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CarbonQuotaDO> getCarbonQuotaPage(CarbonQuotaPageReqVO pageReqVO) {
        return carbonQuotaMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CarbonQuotaDO> getCarbonQuotaList(CarbonQuotaExportReqVO exportReqVO) {
        return carbonQuotaMapper.selectList(exportReqVO);
    }

    @Override
    public List<CarbonQuotaDO> getAllCarbonQuotaList() {
        return carbonQuotaMapper.selectList(new CarbonQuotaExportReqVO());
    }

}
