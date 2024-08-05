package com.sn.platform.module.energy.service.warningthreshold;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdPageReqVO;
import com.sn.platform.module.energy.controller.admin.warningthreshold.vo.WarningThresholdUpdateReqVO;
import com.sn.platform.module.energy.convert.warningthreshold.WarningThresholdConvert;
import com.sn.platform.module.energy.dal.dataobject.warningthreshold.WarningThresholdDO;
import com.sn.platform.module.energy.dal.mysql.warningthreshold.WarningThresholdMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.WARNING_THRESHOLD_NOT_EXISTS;

/**
 * 预警阈值 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class WarningThresholdServiceImpl implements WarningThresholdService {

    @Resource
    private WarningThresholdMapper warningThresholdMapper;

    @Override
    public Long createWarningThreshold(WarningThresholdCreateReqVO createReqVO) {
        // 插入
        WarningThresholdDO warningThreshold = WarningThresholdConvert.INSTANCE.convert(createReqVO);
        warningThresholdMapper.insert(warningThreshold);
        // 返回
        return warningThreshold.getId();
    }

    @Override
    public void updateWarningThreshold(WarningThresholdUpdateReqVO updateReqVO) {
        // 校验存在
        validateWarningThresholdExists(updateReqVO.getId());
        // 更新
        WarningThresholdDO updateObj = WarningThresholdConvert.INSTANCE.convert(updateReqVO);
        warningThresholdMapper.updateById(updateObj);
    }

    @Override
    public void deleteWarningThreshold(Long id) {
        // 校验存在
        validateWarningThresholdExists(id);
        // 删除
        warningThresholdMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private WarningThresholdDO validateWarningThresholdExists(Long id) {
        WarningThresholdDO result = warningThresholdMapper.selectById(id);
        if (result == null) {
            throw exception(WARNING_THRESHOLD_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchWarningThreshold(Set<Long> ids) {
        // 校验存在
        validateWarningThresholdExists(ids);
        // 删除
        warningThresholdMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<WarningThresholdDO> validateWarningThresholdExists(Set<Long> ids) {
        List<WarningThresholdDO> resultList = warningThresholdMapper
            .selectList(WarningThresholdDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(WarningThresholdDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            WARNING_THRESHOLD_NOT_EXISTS.getCode(),
            WARNING_THRESHOLD_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public WarningThresholdDO getWarningThreshold(Long id) {
        return warningThresholdMapper.selectById(id);
    }

    @Override
    public List<WarningThresholdDO> getWarningThresholdList(Collection<Long> ids) {
        return warningThresholdMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<WarningThresholdDO> getWarningThresholdPage(WarningThresholdPageReqVO pageReqVO) {
        return warningThresholdMapper.selectPage(pageReqVO);
    }

    @Override
    public List<WarningThresholdDO> getWarningThresholdList(WarningThresholdExportReqVO exportReqVO) {
        return warningThresholdMapper.selectList(exportReqVO);
    }

    @Override
    public List<WarningThresholdDO> getAllWarningThresholdList() {
        return warningThresholdMapper.selectList(new WarningThresholdExportReqVO());
    }

}
