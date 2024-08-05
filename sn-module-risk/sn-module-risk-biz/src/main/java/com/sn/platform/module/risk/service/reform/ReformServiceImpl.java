package com.sn.platform.module.risk.service.reform;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformExportReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformPageReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformUpdateReqVO;
import com.sn.platform.module.risk.convert.reform.ReformConvert;
import com.sn.platform.module.risk.dal.dataobject.reform.ReformDO;
import com.sn.platform.module.risk.dal.mysql.reform.ReformMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.REFORM_NOT_EXISTS;

/**
 * 风险-隐患整改 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class ReformServiceImpl implements ReformService {

    @Resource
    private ReformMapper reformMapper;

    @Override
    public Long createReform(ReformCreateReqVO createReqVO) {
        // 插入
        ReformDO reform = ReformConvert.INSTANCE.convert(createReqVO);
        reformMapper.insert(reform);
        // 返回
        return reform.getId();
    }
    
    @Override
    public void updateReform(ReformUpdateReqVO updateReqVO) {
        // 校验存在
        validateReformExists(updateReqVO.getId());
        // 更新
        ReformDO updateObj = ReformConvert.INSTANCE.convert(updateReqVO);
        reformMapper.update(
                updateObj,
                Wrappers.<ReformDO>lambdaUpdate()
                        .set(ReformDO::getName, updateObj.getName())
                        .set(ReformDO::getDeptId, updateObj.getDeptId())
                        .set(ReformDO::getDeptName, updateObj.getDeptName())
                        .set(ReformDO::getReformId, updateObj.getReformId())
                        .set(ReformDO::getReformName, updateObj.getReformName())
                        .set(ReformDO::getAcceptanceId, updateObj.getAcceptanceId())
                        .set(ReformDO::getAcceptanceName, updateObj.getAcceptanceName())
                        .set(ReformDO::getReviewId, updateObj.getReformId())
                        .set(ReformDO::getReviewName, updateObj.getReviewName())
                        .set(ReformDO::getTimeLimit, updateObj.getTimeLimit())
                        .set(ReformDO::getDescription, updateObj.getDescription())
                        .eq(ReformDO::getId, updateObj.getId())
        );
    }

    @Override
    public void deleteReform(Long id) {
        // 校验存在
        validateReformExists(id);
        // 删除
        reformMapper.deleteById(id);
    }

    @Override
    public void deleteBatchReform(Set<Long> ids) {
        // 校验存在
        validateBatchReformExists(ids);
        // 删除
        reformMapper.deleteBatchIds(ids);
    }

    private void validateReformExists(Long id) {
        if (reformMapper.selectById(id) == null) {
            throw exception(REFORM_NOT_EXISTS);
        }
    }

    private void validateBatchReformExists(Set<Long> ids) {
        Set<Long> idResult = reformMapper
                .selectList(ReformDO::getId, ids)
                .stream()
                .map(ReformDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    REFORM_NOT_EXISTS.getCode(),
                    REFORM_NOT_EXISTS.getMsg()
                                         .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public ReformDO getReform(Long id) {
        return reformMapper.selectById(id);
    }

    @Override
    public List<ReformDO> getReformList(Collection<Long> ids) {
        return reformMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ReformDO> getReformPage(ReformPageReqVO pageReqVO) {
        return reformMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ReformDO> getReformList(ReformExportReqVO exportReqVO) {
        return reformMapper.selectList(exportReqVO);
    }

}
