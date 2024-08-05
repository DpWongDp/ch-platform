package com.sn.platform.module.risk.service.inspectplanbind;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectplanbind.vo.InspectPlanBindUpdateReqVO;
import com.sn.platform.module.risk.convert.inspectplanbind.InspectPlanBindConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectplanbind.InspectPlanBindDO;
import com.sn.platform.module.risk.dal.mysql.inspectplanbind.InspectPlanBindMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_BIND_NOT_EXISTS;

/**
 * 安全检查计划&检查项目关系 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class InspectPlanBindServiceImpl extends ServiceImpl<InspectPlanBindMapper, InspectPlanBindDO>
        implements InspectPlanBindService {

    @Resource
    private InspectPlanBindMapper inspectPlanBindMapper;

    @Override
    public Long createInspectPlanBind(InspectPlanBindCreateReqVO createReqVO) {
        // 插入
        InspectPlanBindDO inspectPlanBind = InspectPlanBindConvert.INSTANCE.convert(createReqVO);
        inspectPlanBindMapper.insert(inspectPlanBind);
        // 返回
        return inspectPlanBind.getId();
    }

    @Override
    public void updateInspectPlanBind(InspectPlanBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateInspectPlanBindExists(updateReqVO.getId());
        // 更新
        InspectPlanBindDO updateObj = InspectPlanBindConvert.INSTANCE.convert(updateReqVO);
        inspectPlanBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteInspectPlanBind(Long id) {
        // 校验存在
        validateInspectPlanBindExists(id);
        // 删除
        inspectPlanBindMapper.deleteById(id);
    }

    private void validateInspectPlanBindExists(Long id) {
        if (inspectPlanBindMapper.selectById(id) == null) {
            throw exception(INSPECT_PLAN_BIND_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchInspectPlanBind(Set<Long> ids) {
        // 校验存在
        validateInspectPlanBindExists(ids);
        // 删除
        inspectPlanBindMapper.deleteBatchIds(ids);
    }
    
    private void validateInspectPlanBindExists(Set<Long> ids) {
        Set<Long> idResult = inspectPlanBindMapper
                .selectList(InspectPlanBindDO::getId, ids)
                .stream()
                .map(InspectPlanBindDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    INSPECT_PLAN_BIND_NOT_EXISTS.getCode(),
                    INSPECT_PLAN_BIND_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
    }

    @Override
    public InspectPlanBindDO getInspectPlanBind(Long id) {
        return inspectPlanBindMapper.selectById(id);
    }

    @Override
    public List<InspectPlanBindDO> getInspectPlanBindList(Collection<Long> ids) {
        return inspectPlanBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<InspectPlanBindDO> getInspectPlanBindPage(InspectPlanBindPageReqVO pageReqVO) {
        return inspectPlanBindMapper.selectPage(pageReqVO);
    }

    @Override
    public List<InspectPlanBindDO> getInspectPlanBindList(InspectPlanBindExportReqVO exportReqVO) {
        return inspectPlanBindMapper.selectList(exportReqVO);
    }

    @Override
    public void deleteBatchInspectPlanBindByPlanId(Long id) {
        inspectPlanBindMapper.delete(
                Wrappers.<InspectPlanBindDO>lambdaQuery()
                        .eq(InspectPlanBindDO::getPlanId, id)
        );
    }
    
    /**
     * 通过安全检查计划id组装绑定的安全项目id
     * @param planId 安全检查计划id
     * @return 安全项目id，使用,分割
     */
    @Override
    public String generateProjectIdsByPlanId(Long planId) {
        InspectPlanBindExportReqVO exportReqVO = new InspectPlanBindExportReqVO();
        exportReqVO.setPlanId(planId);
        return this.getInspectPlanBindList(exportReqVO)
                .stream()
                .map(InspectPlanBindDO::getProjectId)
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }
}
