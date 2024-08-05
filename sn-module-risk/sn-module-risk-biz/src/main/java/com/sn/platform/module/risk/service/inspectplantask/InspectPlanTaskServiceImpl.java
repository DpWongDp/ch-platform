package com.sn.platform.module.risk.service.inspectplantask;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplantask.vo.InspectPlanTaskUpdateReqVO;
import com.sn.platform.module.risk.convert.inspectplantask.InspectPlanTaskConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplantask.InspectPlanTaskDO;
import com.sn.platform.module.risk.dal.mysql.inspectplantask.InspectPlanTaskMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_TASK_NOT_EXISTS;

/**
 * 检查计划任务 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class InspectPlanTaskServiceImpl implements InspectPlanTaskService {

    @Resource
    private InspectPlanTaskMapper inspectPlanTaskMapper;

    @Override
    public Long createInspectPlanTask(InspectPlanTaskCreateReqVO createReqVO) {
        // 插入
        InspectPlanTaskDO inspectPlanTask = InspectPlanTaskConvert.INSTANCE.convert(createReqVO);
        inspectPlanTaskMapper.insert(inspectPlanTask);
        // 返回
        return inspectPlanTask.getId();
    }

    @Override
    public void updateInspectPlanTask(InspectPlanTaskUpdateReqVO updateReqVO) {
        // 校验存在
        validateInspectPlanTaskExists(updateReqVO.getId());
        // 更新
        InspectPlanTaskDO updateObj = InspectPlanTaskConvert.INSTANCE.convert(updateReqVO);
        inspectPlanTaskMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectPlanTask(Long id) {
        // 校验存在
        validateInspectPlanTaskExists(id);
        // 删除
        inspectPlanTaskMapper.deleteById(id);
    }

    private void validateInspectPlanTaskExists(Long id) {
        if (inspectPlanTaskMapper.selectById(id) == null) {
            throw exception(INSPECT_PLAN_TASK_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchInspectPlanTask(Set<Long> ids) {
        // 校验存在
        validateInspectPlanTaskExists(ids);
        // 删除
        inspectPlanTaskMapper.deleteBatchIds(ids);
    }
    
    private void validateInspectPlanTaskExists(Set<Long> ids) {
        Set<Long> idResult = inspectPlanTaskMapper
                .selectList(InspectPlanTaskDO::getId, ids)
                .stream()
                .map(InspectPlanTaskDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INSPECT_PLAN_TASK_NOT_EXISTS.getCode(),
                    INSPECT_PLAN_TASK_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public InspectPlanTaskDO getInspectPlanTask(Long id) {
        return inspectPlanTaskMapper.selectById(id);
    }

    @Override
    public List<InspectPlanTaskDO> getInspectPlanTaskList(Collection<Long> ids) {
        return inspectPlanTaskMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<InspectPlanTaskDO> getInspectPlanTaskPage(InspectPlanTaskPageReqVO pageReqVO) {
        return inspectPlanTaskMapper.selectPage(pageReqVO);
    }

    @Override
    public List<InspectPlanTaskDO> getInspectPlanTaskList(InspectPlanTaskExportReqVO exportReqVO) {
        return inspectPlanTaskMapper.selectList(exportReqVO);
    }
    
    @Override
    public BaseMapperX<InspectPlanTaskDO> getBaseMapper() {
        return this.inspectPlanTaskMapper;
    }
    
}
