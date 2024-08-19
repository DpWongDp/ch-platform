package com.sn.platform.module.risk.service.assesstask;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessDefinitionRespDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskResultEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoPageReqVO;
import com.sn.platform.module.risk.convert.assesstask.AssessTaskConvert;
import com.sn.platform.module.risk.dal.dataobject.assesstask.AssessTaskDO;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import com.sn.platform.module.risk.dal.mysql.assesstask.AssessTaskMapper;
import com.sn.platform.module.risk.dal.mysql.assesstaskrisk.AssessTaskRiskMapper;
import com.sn.platform.module.risk.enums.assesstask.AssessTaskStateEnum;
import com.sn.platform.module.risk.event.assesstask.AssessTaskEvent;
import com.sn.platform.module.risk.event.enums.RiskEventTypeEnum;
import com.sn.platform.module.risk.service.assesstaskrisk.AssessTaskRiskService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_CREATED_FAIL;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESS_TASK_NOT_EXISTS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESS_TASK_RISK_NOT_ALL_AUDIT;

/**
 * 风险评估任务 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class AssessTaskServiceImpl implements AssessTaskService {

    @Resource
    private AssessTaskMapper assessTaskMapper;
    @Resource
    private AssessTaskRiskService assessTaskRiskService;
    @Resource
    private AssessTaskRiskMapper assessTaskRiskMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private ApplicationEventPublisher eventPublisher;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createAssessTask(AssessTaskCreateReqVO createReqVO) {
        for(RiskRangeVO vo: createReqVO.getRangeList()){
            // 插入评估任务
            AssessTaskDO assessTask = AssessTaskConvert.INSTANCE.convert(createReqVO);
            assessTaskMapper.insert(assessTask);
            //批量插入风险清单信息
            assessTaskRiskService.batchCreateByRange(vo, assessTask.getId());
            //发起 BPM 流程
            //指定下一步处理人
            HashMap<String, List<Long>> userMap = new HashMap<>(16);
            BpmProcessDefinitionRespDTO processDefinition = bpmProcessInstanceApi
                    .getProcessDefinition(null, ProcessKeyEnum.RISK_ASSESS_FLOW.getKey()).getCheckedData();
            //拿到第一个事件
            userMap.put(processDefinition.getStartUserSelectTasks().get(0).getId(),CollUtil.newArrayList(vo.getDispatcherId()));
            CommonResult<String> processInstance = bpmInstanceBizApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                    new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(ProcessKeyEnum.RISK_ASSESS_FLOW.getKey())
                            .setBusinessKey(String.valueOf(assessTask.getId()))
                            .setStartUserSelectAssignees(userMap));
            if(processInstance.isError()){
                throw exception(PROCESS_INSTANCE_CREATED_FAIL);
            }

            //更新业务状态和流程id
            AssessTaskDO assessTaskDO = new AssessTaskDO().setId(assessTask.getId()).setInstanceId(processInstance.getData())
                    .setState(AssessTaskStateEnum.LEADER_COLLECT.getCode());
            assessTaskMapper.updateById(assessTaskDO);

            //推送到事件中心
            this.publishToEvent(assessTaskDO);

        }
    }

    @Override
    public void updateAssessTask(AssessTaskUpdateReqVO updateReqVO) {
        // 校验存在
        validateAssessTaskExists(updateReqVO.getId());
        // 更新
        AssessTaskDO updateObj = AssessTaskConvert.INSTANCE.convert(updateReqVO);
        assessTaskMapper.updateById(updateObj);
    }

    @Override
    public void deleteAssessTask(Long id) {
        // 校验存在
        validateAssessTaskExists(id);
        // 删除
        assessTaskMapper.deleteById(id);
    }

    private void validateAssessTaskExists(Long id) {
        if (assessTaskMapper.selectById(id) == null) {
            throw exception(ASSESS_TASK_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchAssessTask(Set<Long> ids) {
        // 校验存在
        validateAssessTaskExists(ids);
        // 删除
        assessTaskMapper.deleteBatchIds(ids);
    }

    private void validateAssessTaskExists(Set<Long> ids) {
        Set<Long> idResult = assessTaskMapper
            .selectList(AssessTaskDO::getId, ids)
            .stream()
            .map(AssessTaskDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ASSESS_TASK_NOT_EXISTS.getCode(),
            ASSESS_TASK_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public AssessTaskRespVO getAssessTask(ObjectInfoReqVO reqVO) {
        AssessTaskRespVO respVO = assessTaskMapper.getInfoById(reqVO.getId());

        AssessTaskRiskDO assessTaskRisk = assessTaskRiskMapper.selectOne(new LambdaQueryWrapper<AssessTaskRiskDO>()
                .eq(AssessTaskRiskDO::getAssessTaskId, reqVO.getId())
                .eq(AssessTaskRiskDO::getRiskId, reqVO.getObjectId())
                .eq(AssessTaskRiskDO::getRiskVersion, reqVO.getObjectVersion()));

        if(ObjectUtil.isNotEmpty(assessTaskRisk)){
            respVO.setAssessTaskRiskId(assessTaskRisk.getId());
            respVO.setAssessTaskRiskInstanceId(assessTaskRisk.getInstanceId());
            respVO.setAssessTaskRiskState(assessTaskRisk.getState());
        }
        //查询风清单列表信息
        List<RiskInfoListVO> infoList = assessTaskMapper.getInfoByAssessTask(reqVO);
        //一键排序进行序号保存
        if(ObjectUtil.isNotEmpty(reqVO.getIsSort()) && reqVO.getIsSort()){
            for (int i = 0 ; i < infoList.size(); i++){
                assessTaskRiskMapper.updateById(new AssessTaskRiskDO().setId(infoList.get(i).getAssessTaskRiskId())
                        .setIndexSort(i));
            }
        }
        respVO.setRiskInfoList(infoList);
        return respVO;
    }

    @Override
    public AssessTaskRespVO handleAssessTask(ObjectInfoReqVO reqVO) {
        AssessTaskRespVO respVO = assessTaskMapper.getInfoById(reqVO.getId());
        //查询风险对象列表信息
        respVO.setRiskObjectList(
                assessTaskMapper.getObjectByRange(respVO.getId()));
        return respVO;
    }

    @Override
    public List<AssessTaskRespVO> getAssessTaskList(Collection<Long> ids) {
        return assessTaskMapper.getInfoByIds(ids);
    }

    @Override
    public PageResult<AssessTaskRespVO> getAssessTaskPage(AssessTaskPageReqVO pageReqVO) {
        Page<AssessTaskRespVO> page =new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<AssessTaskRespVO> iPage = assessTaskMapper.selectPage(page, pageReqVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<AssessTaskDO> getAssessTaskList(AssessTaskExportReqVO exportReqVO) {
        return assessTaskMapper.selectList(exportReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approveTask(AssessTaskHandleReqVO reqVO) {
        //领导汇总只有业务员全部已审核才能提交
        if(!assessTaskRiskService.validateAllAudit(reqVO.getBusinessId())){
            throw exception(ASSESS_TASK_RISK_NOT_ALL_AUDIT);
        }

        CommonResult<TaskRespResultDTO> result = bpmTaskApi.approveResult(reqVO);
        result.checkError();

        //更新业务状态
        AssessTaskDO assessTaskDO = assessTaskMapper.selectById(reqVO.getBusinessId());
        AssessTaskStateEnum assessTaskState = AssessTaskStateEnum.valueOf(assessTaskDO.getState());
        //更新业务状态
        if(ObjectUtil.isEmpty(reqVO.getResult()) || TaskResultEnum.APPROVE.getResult().equals(reqVO.getResult())){
            AssessTaskDO updateDO = new AssessTaskDO().setId(reqVO.getBusinessId())
                    .setState(assessTaskState.getApproveType().getCode());
            // 最终汇总更新实际提交时间
            if(AssessTaskStateEnum.CHECKED.getCode().equals(assessTaskState.getApproveType().getCode())){
                updateDO.setActualCommitTime(LocalDateTime.now());
            }
            assessTaskMapper.updateById(updateDO);
            //推送到事件中心
            this.publishToEvent(assessTaskDO);
        }else if(TaskResultEnum.REJECT.getResult().equals(reqVO.getResult())){
            AssessTaskDO updateDO = new AssessTaskDO().setId(reqVO.getBusinessId())
                    .setState(assessTaskState.getRejectType().getCode());
            assessTaskMapper.updateById(updateDO);
            //推送到事件中心
            this.publishToEvent(updateDO);
        }
    }

    @Override
    public PageResult<RiskReportReqVO> getInfoByExportIdPage(RiskInfoPageReqVO pageVO) {
        Page<RiskReportReqVO> page =new Page<>(pageVO.getPageNo(), pageVO.getPageSize());
        IPage<RiskReportReqVO> iPage = assessTaskMapper.getInfoByExportId(page, pageVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    /**
     * 事件推送方法
     * 对于风险评估而言。只需要在创建和提交的时候通知到事件中心即可
     * @param data 数据(VO/DO/DTO)
     */
    private void publishToEvent(Object data) {
        // 推送事件
        AssessTaskEvent event = AssessTaskEvent.of(data);
        BeanUtil.copyProperties(data, event);
        event.setExtended(RiskEventTypeEnum.RISK.getSource());
        eventPublisher.publishEvent(event);
    }

}
