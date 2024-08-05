package com.sn.platform.module.risk.service.check;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypePageReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeUpdateReqVO;
import com.sn.platform.module.risk.convert.check.CheckTypeConvert;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import com.sn.platform.module.risk.dal.mysql.check.CheckTypeMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.CHECK_TYPE_NOT_EXISTS;

/**
 * 风险-检查类型 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class CheckTypeServiceImpl implements CheckTypeService {

    @Resource
    private CheckTypeMapper checkTypeMapper;

    @Override
    public Long createCheckType(CheckTypeCreateReqVO createReqVO) {
        // 插入
        CheckTypeDO checkType = CheckTypeConvert.INSTANCE.convert(createReqVO);
        checkTypeMapper.insert(checkType);
        // 返回
        return checkType.getId();
    }

    @Override
    public void updateCheckType(CheckTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateCheckTypeExists(updateReqVO.getId());
        // 更新
        CheckTypeDO updateObj = CheckTypeConvert.INSTANCE.convert(updateReqVO);
        checkTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteCheckType(Long id) {
        // 校验存在
        validateCheckTypeExists(id);
        // 删除
        checkTypeMapper.deleteById(id);
    }

    @Override
    public void deleteBatchCheckType(Set<Long> ids) {
        // 校验存在
        validateCheckTypeExists(ids);
        // 删除
        checkTypeMapper.deleteBatchIds(ids);
    }

    private void validateCheckTypeExists(Long id) {
        if (checkTypeMapper.selectById(id) == null) {
            throw exception(CHECK_TYPE_NOT_EXISTS);
        }
    }

    private void validateCheckTypeExists(Set<Long> ids) {
        Set<Long> idResult = checkTypeMapper
                .selectList(CheckTypeDO::getId, ids)
                .stream()
                .map(CheckTypeDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    CHECK_TYPE_NOT_EXISTS.getCode(),
                    CHECK_TYPE_NOT_EXISTS.getMsg()
                                         .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public CheckTypeDO getCheckType(Long id) {
        return checkTypeMapper.selectById(id);
    }

    @Override
    public List<CheckTypeDO> getCheckTypeList(Collection<Long> ids) {
        return checkTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<CheckTypeDO> getCheckTypePage(CheckTypePageReqVO pageReqVO) {
        return checkTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CheckTypeDO> getCheckTypeList(CheckTypeExportReqVO exportReqVO) {
        return checkTypeMapper.selectList(exportReqVO);
    }

}
