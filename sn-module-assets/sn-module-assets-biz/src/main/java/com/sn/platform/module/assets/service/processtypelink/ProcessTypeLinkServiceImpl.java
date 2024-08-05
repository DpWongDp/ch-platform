package com.sn.platform.module.assets.service.processtypelink;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkExportReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkPageReqVO;
import com.sn.platform.module.assets.controller.admin.processtypelink.vo.ProcessTypeLinkUpdateReqVO;
import com.sn.platform.module.assets.convert.processtypelink.ProcessTypeLinkConvert;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import com.sn.platform.module.assets.dal.mysql.processtypelink.ProcessTypeLinkMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PROCESS_TYPE_LINK_NOT_EXISTS;

/**
 * 生产工艺映射 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class ProcessTypeLinkServiceImpl implements ProcessTypeLinkService {

    @Resource
    private ProcessTypeLinkMapper processTypeLinkMapper;

    @Override
    public Long createProcessTypeLink(ProcessTypeLinkCreateReqVO createReqVO) {
        // 插入
        ProcessTypeLinkDO processTypeLink = ProcessTypeLinkConvert.INSTANCE.convert(createReqVO);
        processTypeLinkMapper.insert(processTypeLink);
        // 返回
        return processTypeLink.getId();
    }

    @Override
    public void updateProcessTypeLink(ProcessTypeLinkUpdateReqVO updateReqVO) {
        // 校验存在
        validateProcessTypeLinkExists(updateReqVO.getId());
        // 更新
        ProcessTypeLinkDO updateObj = ProcessTypeLinkConvert.INSTANCE.convert(updateReqVO);
        processTypeLinkMapper.updateById(updateObj);
    }

    @Override
    public void deleteProcessTypeLink(Long id) {
        // 校验存在
        validateProcessTypeLinkExists(id);
        // 删除
        processTypeLinkMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ProcessTypeLinkDO validateProcessTypeLinkExists(Long id) {
        ProcessTypeLinkDO result = processTypeLinkMapper.selectById(id);
        if (result == null) {
            throw exception(PROCESS_TYPE_LINK_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchProcessTypeLink(Set<Long> ids) {
        // 校验存在
        validateProcessTypeLinkExists(ids);
        // 删除
        processTypeLinkMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ProcessTypeLinkDO> validateProcessTypeLinkExists(Set<Long> ids) {
        List<ProcessTypeLinkDO> resultList = processTypeLinkMapper
            .selectList(ProcessTypeLinkDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(ProcessTypeLinkDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PROCESS_TYPE_LINK_NOT_EXISTS.getCode(),
            PROCESS_TYPE_LINK_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ProcessTypeLinkDO getProcessTypeLink(Long id) {
        return processTypeLinkMapper.selectById(id);
    }

    @Override
    public List<ProcessTypeLinkDO> getProcessTypeLinkList(Collection<Long> ids) {
        return processTypeLinkMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProcessTypeLinkDO> getProcessTypeLinkPage(ProcessTypeLinkPageReqVO pageReqVO) {
        return processTypeLinkMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProcessTypeLinkDO> getProcessTypeLinkList(ProcessTypeLinkExportReqVO exportReqVO) {
        return processTypeLinkMapper.selectList(exportReqVO);
    }

    @Override
    public List<ProcessTypeLinkDO> getAllProcessTypeLinkList() {
        return processTypeLinkMapper.selectList(new ProcessTypeLinkExportReqVO());
    }

}
