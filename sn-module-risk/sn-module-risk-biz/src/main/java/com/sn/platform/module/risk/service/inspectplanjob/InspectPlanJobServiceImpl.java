package com.sn.platform.module.risk.service.inspectplanjob;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanjob.vo.InspectPlanJobUpdateReqVO;
import com.sn.platform.module.risk.convert.inspectplanjob.InspectPlanJobConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplanjob.InspectPlanJobDO;
import com.sn.platform.module.risk.dal.mysql.inspectplanjob.InspectPlanJobMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_JOB_NOT_EXISTS;

/**
 * 检查计划定时任务 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class InspectPlanJobServiceImpl implements InspectPlanJobService {

    @Resource
    private InspectPlanJobMapper inspectPlanJobMapper;

    @Override
    public Long createInspectPlanJob(InspectPlanJobCreateReqVO createReqVO) {
        // 插入
        InspectPlanJobDO inspectPlanJob = InspectPlanJobConvert.INSTANCE.convert(createReqVO);
        inspectPlanJobMapper.insert(inspectPlanJob);
        // 返回
        return inspectPlanJob.getId();
    }

    @Override
    public void updateInspectPlanJob(InspectPlanJobUpdateReqVO updateReqVO) {
        // 校验存在
        validateInspectPlanJobExists(updateReqVO.getId());
        // 更新
        InspectPlanJobDO updateObj = InspectPlanJobConvert.INSTANCE.convert(updateReqVO);
        inspectPlanJobMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectPlanJob(Long id) {
        // 校验存在
        validateInspectPlanJobExists(id);
        // 删除
        inspectPlanJobMapper.deleteById(id);
    }

    private void validateInspectPlanJobExists(Long id) {
        if (inspectPlanJobMapper.selectById(id) == null) {
            throw exception(INSPECT_PLAN_JOB_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchInspectPlanJob(Set<Long> ids) {
        // 校验存在
        Set<Long> existIds = validateInspectPlanJobExists(ids);
        // 删除
        if (CollUtil.isNotEmpty(existIds)) {
            inspectPlanJobMapper.deleteBatchIds(existIds);
        }
    }
    
    private Set<Long> validateInspectPlanJobExists(Set<Long> ids) {
        Set<Long> idResult = inspectPlanJobMapper
                .selectList(InspectPlanJobDO::getId, ids)
                .stream()
                .map(InspectPlanJobDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INSPECT_PLAN_JOB_NOT_EXISTS.getCode(),
                    INSPECT_PLAN_JOB_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return SetUtils.intersection(ids, idResult);
    }

    @Override
    public InspectPlanJobDO getInspectPlanJob(Long id) {
        return inspectPlanJobMapper.selectById(id);
    }

    @Override
    public List<InspectPlanJobDO> getInspectPlanJobList(Collection<Long> ids) {
        return inspectPlanJobMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<InspectPlanJobDO> getInspectPlanJobPage(InspectPlanJobPageReqVO pageReqVO) {
        return inspectPlanJobMapper.selectPage(pageReqVO);
    }

    @Override
    public List<InspectPlanJobDO> getInspectPlanJobList(InspectPlanJobExportReqVO exportReqVO) {
        return inspectPlanJobMapper.selectList(exportReqVO);
    }
    
    @Override
    public BaseMapperX<InspectPlanJobDO> getBaseMapper() {
        return this.inspectPlanJobMapper;
    }
    
}
