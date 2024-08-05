package com.sn.platform.module.energy.service.targetmanage;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageCreateReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageExportReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManagePageReqVO;
import com.sn.platform.module.energy.controller.admin.targetmanage.vo.TargetManageUpdateReqVO;
import com.sn.platform.module.energy.convert.targetmanage.TargetManageConvert;
import com.sn.platform.module.energy.dal.dataobject.targetmanage.TargetManageDO;
import com.sn.platform.module.energy.dal.mysql.targetmanage.TargetManageMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.TARGET_MANAGE_NOT_EXISTS;

/**
 * 能效目标管理 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class TargetManageServiceImpl implements TargetManageService {
    
    @Resource
    private TargetManageMapper targetManageMapper;
    
    @Override
    public Long createTargetManage(TargetManageCreateReqVO createReqVO) {
        // 插入
        TargetManageDO targetManage = TargetManageConvert.INSTANCE.convert(createReqVO);
        targetManageMapper.insert(targetManage);
        // 返回
        return targetManage.getId();
    }
    
    @Override
    public void updateTargetManage(TargetManageUpdateReqVO updateReqVO) {
        // 校验存在
        validateTargetManageExists(updateReqVO.getId());
        // 更新
        TargetManageDO updateObj = TargetManageConvert.INSTANCE.convert(updateReqVO);
        targetManageMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteTargetManage(Long id) {
        // 校验存在
        validateTargetManageExists(id);
        // 删除
        targetManageMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private TargetManageDO validateTargetManageExists(Long id) {
        TargetManageDO result = targetManageMapper.selectById(id);
        if (result == null) {
            throw exception(TARGET_MANAGE_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchTargetManage(Set<Long> ids) {
        // 校验存在
        validateTargetManageExists(ids);
        // 删除
        targetManageMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<TargetManageDO> validateTargetManageExists(Set<Long> ids) {
        List<TargetManageDO> resultList = targetManageMapper
                .selectList(TargetManageDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(TargetManageDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    TARGET_MANAGE_NOT_EXISTS.getCode(),
                    TARGET_MANAGE_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public TargetManageDO getTargetManage(Long id) {
        return targetManageMapper.selectById(id);
    }
    
    @Override
    public List<TargetManageDO> getTargetManageList(Collection<Long> ids) {
        return targetManageMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<TargetManageDO> getTargetManagePage(TargetManagePageReqVO pageReqVO) {
        return targetManageMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<TargetManageDO> getTargetManageList(TargetManageExportReqVO exportReqVO) {
        return targetManageMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<TargetManageDO> getAllTargetManageList() {
        return targetManageMapper.selectList(new TargetManageExportReqVO());
    }
    
}
