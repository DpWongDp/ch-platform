package com.sn.platform.module.assets.service.processdetailtype;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeUpdateReqVO;
import com.sn.platform.module.assets.convert.processdetailtype.ProcessDetailTypeConvert;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import com.sn.platform.module.assets.dal.mysql.processdetailtype.ProcessDetailTypeMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_DETAIL_TYPE_NOT_EXISTS;

/**
 * 生产工艺详细工艺 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class ProcessDetailTypeServiceImpl implements ProcessDetailTypeService {

    @Resource
    private ProcessDetailTypeMapper processDetailTypeMapper;

    @Override
    public Long createProcessDetailType(ProcessDetailTypeCreateReqVO createReqVO) {
        // 插入
        ProcessDetailTypeDO processDetailType = ProcessDetailTypeConvert.INSTANCE.convert(createReqVO);
        processDetailTypeMapper.insert(processDetailType);
        // 返回
        return processDetailType.getId();
    }

    @Override
    public void updateProcessDetailType(ProcessDetailTypeUpdateReqVO updateReqVO) {
        // 校验存在
        validateProcessDetailTypeExists(updateReqVO.getId());
        // 更新
        ProcessDetailTypeDO updateObj = ProcessDetailTypeConvert.INSTANCE.convert(updateReqVO);
        processDetailTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteProcessDetailType(Long id) {
        // 校验存在
        validateProcessDetailTypeExists(id);
        // 删除
        processDetailTypeMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ProcessDetailTypeDO validateProcessDetailTypeExists(Long id) {
        ProcessDetailTypeDO result = processDetailTypeMapper.selectById(id);
        if (result == null) {
            throw exception(PROCESS_DETAIL_TYPE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchProcessDetailType(Set<Long> ids) {
        // 校验存在
        validateProcessDetailTypeExists(ids);
        // 删除
        processDetailTypeMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ProcessDetailTypeDO> validateProcessDetailTypeExists(Set<Long> ids) {
        List<ProcessDetailTypeDO> resultList = processDetailTypeMapper
            .selectList(ProcessDetailTypeDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(ProcessDetailTypeDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PROCESS_DETAIL_TYPE_NOT_EXISTS.getCode(),
            PROCESS_DETAIL_TYPE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ProcessDetailTypeDO getProcessDetailType(Long id) {
        return processDetailTypeMapper.selectById(id);
    }

    @Override
    public List<ProcessDetailTypeDO> getProcessDetailTypeList(Collection<Long> ids) {
        return processDetailTypeMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProcessDetailTypeDO> getProcessDetailTypePage(ProcessDetailTypePageReqVO pageReqVO) {
        return processDetailTypeMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProcessDetailTypeDO> getProcessDetailTypeList(ProcessDetailTypeExportReqVO exportReqVO) {
        return processDetailTypeMapper.selectList(exportReqVO);
    }

    @Override
    public List<ProcessDetailTypeDO> getAllProcessDetailTypeList() {
        return processDetailTypeMapper.selectList(new ProcessDetailTypeExportReqVO());
    }

}
