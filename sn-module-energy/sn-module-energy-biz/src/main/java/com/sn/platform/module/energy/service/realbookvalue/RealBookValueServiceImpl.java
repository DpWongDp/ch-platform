package com.sn.platform.module.energy.service.realbookvalue;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueCreateReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueExportReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValuePageReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueUpdateReqVO;
import com.sn.platform.module.energy.convert.realbookvalue.RealBookValueConvert;
import com.sn.platform.module.energy.dal.dataobject.realbookvalue.RealBookValueDO;
import com.sn.platform.module.energy.dal.mysql.realbookvalue.RealBookValueMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.REAL_BOOK_VALUE_NOT_EXISTS;

/**
 * 实际产值 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class RealBookValueServiceImpl implements RealBookValueService {
    
    @Resource
    private RealBookValueMapper realBookValueMapper;
    
    @Override
    public Long createRealBookValue(RealBookValueCreateReqVO createReqVO) {
        // 插入
        RealBookValueDO realBookValue = RealBookValueConvert.INSTANCE.convert(createReqVO);
        realBookValueMapper.insert(realBookValue);
        // 返回
        return realBookValue.getId();
    }
    
    @Override
    public void updateRealBookValue(RealBookValueUpdateReqVO updateReqVO) {
        // 校验存在
        validateRealBookValueExists(updateReqVO.getId());
        // 更新
        RealBookValueDO updateObj = RealBookValueConvert.INSTANCE.convert(updateReqVO);
        realBookValueMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteRealBookValue(Long id) {
        // 校验存在
        validateRealBookValueExists(id);
        // 删除
        realBookValueMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private RealBookValueDO validateRealBookValueExists(Long id) {
        RealBookValueDO result = realBookValueMapper.selectById(id);
        if (result == null) {
            throw exception(REAL_BOOK_VALUE_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchRealBookValue(Set<Long> ids) {
        // 校验存在
        validateRealBookValueExists(ids);
        // 删除
        realBookValueMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<RealBookValueDO> validateRealBookValueExists(Set<Long> ids) {
        List<RealBookValueDO> resultList = realBookValueMapper
                .selectList(RealBookValueDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(RealBookValueDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    REAL_BOOK_VALUE_NOT_EXISTS.getCode(),
                    REAL_BOOK_VALUE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public RealBookValueDO getRealBookValue(Long id) {
        return realBookValueMapper.selectById(id);
    }
    
    @Override
    public List<RealBookValueDO> getRealBookValueList(Collection<Long> ids) {
        return realBookValueMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<RealBookValueDO> getRealBookValuePage(RealBookValuePageReqVO pageReqVO) {
        return realBookValueMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<RealBookValueDO> getRealBookValueList(RealBookValueExportReqVO exportReqVO) {
        return realBookValueMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<RealBookValueDO> getAllRealBookValueList() {
        return realBookValueMapper.selectList(new RealBookValueExportReqVO());
    }
    
}
