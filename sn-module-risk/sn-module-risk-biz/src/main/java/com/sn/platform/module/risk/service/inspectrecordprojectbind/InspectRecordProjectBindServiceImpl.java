package com.sn.platform.module.risk.service.inspectrecordprojectbind;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecordprojectbind.vo.InspectRecordProjectBindUpdateReqVO;
import com.sn.platform.module.risk.convert.inspectrecordprojectbind.InspectRecordProjectBindConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectrecordprojectbind.InspectRecordProjectBindDO;
import com.sn.platform.module.risk.dal.mysql.inspectrecordprojectbind.InspectRecordProjectBindMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS;

/**
 * 安全检查记录关系 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InspectRecordProjectBindServiceImpl extends ServiceImpl<InspectRecordProjectBindMapper, InspectRecordProjectBindDO>
        implements InspectRecordProjectBindService {
    
    @Resource
    private InspectRecordProjectBindMapper inspectRecordProjectBindMapper;
    
    @Override
    public Long createInspectRecordProjectBind(InspectRecordProjectBindCreateReqVO createReqVO) {
        // 插入
        InspectRecordProjectBindDO inspectRecordProjectBind = InspectRecordProjectBindConvert.INSTANCE.convert(createReqVO);
        inspectRecordProjectBindMapper.insert(inspectRecordProjectBind);
        // 返回
        return inspectRecordProjectBind.getId();
    }
    
    @Override
    public void updateInspectRecordProjectBind(InspectRecordProjectBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateInspectRecordProjectBindExists(updateReqVO.getId());
        // 更新
        InspectRecordProjectBindDO updateObj = InspectRecordProjectBindConvert.INSTANCE.convert(updateReqVO);
        inspectRecordProjectBindMapper.updateById(updateObj);
    }
    
    @Override
    public void deleteInspectRecordProjectBind(Long id) {
        // 校验存在
        validateInspectRecordProjectBindExists(id);
        // 删除
        inspectRecordProjectBindMapper.deleteById(id);
    }
    
    @SuppressWarnings("ALL")
    private InspectRecordProjectBindDO validateInspectRecordProjectBindExists(Long id) {
        InspectRecordProjectBindDO result = inspectRecordProjectBindMapper.selectById(id);
        if (result == null) {
            throw exception(INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS);
        }
        return result;
    }
    
    @Override
    public void deleteBatchInspectRecordProjectBind(Set<Long> ids) {
        // 校验存在
        validateInspectRecordProjectBindExists(ids);
        // 删除
        inspectRecordProjectBindMapper.deleteBatchIds(ids);
    }
    
    @SuppressWarnings("ALL")
    private List<InspectRecordProjectBindDO> validateInspectRecordProjectBindExists(Set<Long> ids) {
        List<InspectRecordProjectBindDO> resultList = inspectRecordProjectBindMapper
                .selectList(InspectRecordProjectBindDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(InspectRecordProjectBindDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS.getCode(),
                    INSPECT_RECORD_PROJECT_BIND_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }
    
    @Override
    public InspectRecordProjectBindDO getInspectRecordProjectBind(Long id) {
        return inspectRecordProjectBindMapper.selectById(id);
    }
    
    @Override
    public List<InspectRecordProjectBindDO> getInspectRecordProjectBindList(Collection<Long> ids) {
        return inspectRecordProjectBindMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<InspectRecordProjectBindDO> getInspectRecordProjectBindPage(InspectRecordProjectBindPageReqVO pageReqVO) {
        return inspectRecordProjectBindMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<InspectRecordProjectBindDO> getInspectRecordProjectBindList(InspectRecordProjectBindExportReqVO exportReqVO) {
        return inspectRecordProjectBindMapper.selectList(exportReqVO);
    }
    
    @Override
    public List<InspectRecordProjectBindDO> getAllInspectRecordProjectBindList() {
        return inspectRecordProjectBindMapper.selectList(new InspectRecordProjectBindExportReqVO());
    }
    
    @Override
    public List<InspectRecordProjectBindDO> getInspectRecordProjectBindByRecordId(Long recordId) {
        return inspectRecordProjectBindMapper.selectList(InspectRecordProjectBindDO::getInspectRecordId, recordId);
    }
    
}
