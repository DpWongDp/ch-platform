package com.sn.platform.module.risk.service.assesstaskrisk;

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
import com.sn.platform.module.risk.controller.admin.assesstask.vo.RiskRangeVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.convert.assesstaskrisk.AssessTaskRiskConvert;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import com.sn.platform.module.risk.dal.mysql.assesstaskrisk.AssessTaskRiskMapper;
import com.sn.platform.module.risk.dal.mysql.riskinfo.RiskInfoMapper;
import com.sn.platform.module.risk.enums.assesstaskrisk.AssessRiskObjectStateEnum;
import com.sn.platform.module.risk.enums.riskinfo.RiskTypeEnum;
import com.sn.platform.module.risk.event.assesstask.AssessTaskEvent;
import com.sn.platform.module.risk.event.enums.RiskEventTypeEnum;
import com.sn.platform.module.risk.service.riskinfo.RiskInfoService;
import org.apache.commons.collections4.SetUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static com.sn.platform.module.bpm.enums.ErrorCodeConstants.PROCESS_INSTANCE_CREATED_FAIL;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ASSESS_TASK_RISK_NOT_EXISTS;

/**
 * 风险评估任务-风险清单 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class AssessTaskRiskServiceImpl implements AssessTaskRiskService {

    @Resource
    private AssessTaskRiskMapper assessTaskRiskMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private RiskInfoMapper riskInfoMapper;
    @Resource
    private RiskInfoService riskInfoService;
    @Resource
    private ApplicationEventPublisher eventPublisher;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchCreateByRange(RiskRangeVO rangeVO, Long assessTaskId) {
        List<RiskInfoDO> riskInfoByRange = assessTaskRiskMapper.getRiskInfoByRange(rangeVO);
        if(!riskInfoByRange.isEmpty()){
            List<AssessTaskRiskDO> assessTaskRiskList = new ArrayList<>();
            for(RiskInfoDO info: riskInfoByRange){
                //将所有清单版本+1再进行关系绑定，防止报告会被篡改
                info.setVersion(info.getVersion() + 1);
                if(ObjectUtil.isNotEmpty(info.getRangeVersion())){
                    info.setRangeVersion(info.getRangeVersion() + 1);
                }
                if(ObjectUtil.isNotEmpty(info.getObjectVersion())){
                    info.setObjectVersion(info.getObjectVersion() + 1);
                }

                //关系绑定
                AssessTaskRiskDO reqVO = new AssessTaskRiskDO();
                reqVO.setRiskId(info.getId());
                reqVO.setRiskVersion(info.getVersion());
                reqVO.setRiskType(info.getType());
                reqVO.setAssessTaskId(assessTaskId);
                reqVO.setBasics(1);
                if(RiskTypeEnum.RISK_RANGE.getKey().equals(info.getType())){
                    reqVO.setDispatcherId(rangeVO.getDispatcherId());
                    reqVO.setDispatcherName(rangeVO.getDispatcherName());
                }
                assessTaskRiskList.add(reqVO);
            }
            //先批量新增清单
            riskInfoMapper.insertBatch(riskInfoByRange);
            //绑定关系
            assessTaskRiskMapper.insertBatch(assessTaskRiskList);
        }
    }

    @Override
    public List<RiskInfoRespVO> getTaskRiskByRange(RiskRangeVO rangeVO) {
        return assessTaskRiskMapper.getTaskRiskByRange(rangeVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createAssessTaskRisk(AssessTaskRiskCreateReqVO createReqVO) {
        //获取业务数据
        AssessTaskRiskDO assessTaskRiskDO = assessTaskRiskMapper.selectOne(new LambdaQueryWrapper<AssessTaskRiskDO>()
                .eq(AssessTaskRiskDO::getAssessTaskId, createReqVO.getAssessTaskId())
                .eq(AssessTaskRiskDO::getRiskId, createReqVO.getRiskId())
                .eq(AssessTaskRiskDO::getRiskVersion, createReqVO.getRiskVersion()));
        if(ObjectUtil.isEmpty(assessTaskRiskDO)){
            throw exception(ASSESS_TASK_RISK_NOT_EXISTS);
        }

        //发起 BPM 流程
        //指定下一步处理人
        HashMap<String, List<Long>> userMap = new HashMap<>(16);
        BpmProcessDefinitionRespDTO processDefinition = bpmProcessInstanceApi
                .getProcessDefinition(null, ProcessKeyEnum.RISK_TASK_FLOW.getKey()).getCheckedData();
        //TODO 判空  这里看看能不能优化
        //指派业务员
        userMap.put(processDefinition.getStartUserSelectTasks().get(0).getId(),CollUtil.newArrayList(createReqVO.getDispatcherId()));
        CommonResult<String> processInstance = bpmInstanceBizApi.createProcessInstance(SecurityFrameworkUtils.getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(ProcessKeyEnum.RISK_TASK_FLOW.getKey())
                        .setBusinessKey(String.valueOf(assessTaskRiskDO.getId()))
                        .setStartUserSelectAssignees(userMap));
        if(processInstance.isError()){
            throw exception(PROCESS_INSTANCE_CREATED_FAIL);
        }

        //更新业务状态和流程id
        AssessTaskRiskDO updateDO = new AssessTaskRiskDO().setId(assessTaskRiskDO.getId())
                .setDispatcherId(createReqVO.getDispatcherId()).setDispatcherName(createReqVO.getDispatcherName())
                .setInstanceId(processInstance.getData()).setState(AssessRiskObjectStateEnum.SALESMAN_AUDIT.getCode());
        assessTaskRiskMapper.updateById(updateDO);

        //推送到事件中心
        this.publishToEvent(updateDO);
        // 返回
        return assessTaskRiskDO.getId();
    }

    @Override
    public void updateAssessTaskRisk(AssessTaskRiskUpdateReqVO updateReqVO) {
        // 校验存在
        validateAssessTaskRiskExists(updateReqVO.getId());
        // 更新
        AssessTaskRiskDO updateObj = AssessTaskRiskConvert.INSTANCE.convert(updateReqVO);
        assessTaskRiskMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdate(List<UpdateSortReqVO> vos) {
        List<AssessTaskRiskDO> taskRiskList = new ArrayList<>();
        for(UpdateSortReqVO vo: vos){
            AssessTaskRiskDO assessTaskRiskDO = new AssessTaskRiskDO();
            assessTaskRiskDO.setId(vo.getId());
            assessTaskRiskDO.setIndexSort(vo.getIndexSort());
            assessTaskRiskDO.setDescription(vo.getDescription());
            taskRiskList.add(assessTaskRiskDO);
        }
        assessTaskRiskMapper.updateBatch(taskRiskList);
    }

    @Override
    public void deleteAssessTaskRisk(Long id) {
        // 校验存在
        validateAssessTaskRiskExists(id);
        // 删除
        assessTaskRiskMapper.deleteById(id);
    }

    private void validateAssessTaskRiskExists(Long id) {
        if (assessTaskRiskMapper.selectById(id) == null) {
            throw exception(ASSESS_TASK_RISK_NOT_EXISTS);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRiskInfo(Long id, Integer version) {
        //删除绑定关系
        AssessTaskRiskDO assessTaskRiskDO = assessTaskRiskMapper.selectOne(new LambdaQueryWrapper<AssessTaskRiskDO>()
                .eq(AssessTaskRiskDO::getRiskId, id).eq(AssessTaskRiskDO::getRiskVersion, version)
                .eq(AssessTaskRiskDO::getRiskType, 3));
        if(null == assessTaskRiskDO){
            throw exception(ASSESS_TASK_RISK_NOT_EXISTS);
        }
        assessTaskRiskMapper.deleteById(assessTaskRiskDO.getId());

        //删除清单信息
        riskInfoService.deleteInfo(id, version);
    }

    @Override
    public void deleteBatchAssessTaskRisk(Set<Long> ids) {
        // 校验存在
        validateAssessTaskRiskExists(ids);
        // 删除
        assessTaskRiskMapper.deleteBatchIds(ids);
    }

    private void validateAssessTaskRiskExists(Set<Long> ids) {
        Set<Long> idResult = assessTaskRiskMapper
            .selectList(AssessTaskRiskDO::getId, ids)
            .stream()
            .map(AssessTaskRiskDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            ASSESS_TASK_RISK_NOT_EXISTS.getCode(),
            ASSESS_TASK_RISK_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public AssessTaskRiskDO getAssessTaskRisk(Long id) {
        return assessTaskRiskMapper.selectById(id);
    }

    @Override
    public List<AssessTaskRiskDO> getAssessTaskRiskList(Collection<Long> ids) {
        return assessTaskRiskMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<AssessTaskRiskRespVO> getAssessTaskRiskPage(AssessTaskRiskPageReqVO pageReqVO) {
        Page<AssessTaskRiskRespVO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        IPage<AssessTaskRiskRespVO> iPage = assessTaskRiskMapper.selectPage(page, pageReqVO);
        return new PageResult<>(iPage.getRecords(), iPage.getTotal());
    }

    @Override
    public List<AssessTaskRiskDO> getAssessTaskRiskList(AssessTaskRiskExportReqVO exportReqVO) {
        return assessTaskRiskMapper.selectList(exportReqVO);
    }

    @Override
    public void approveTask(AssessTaskRiskHandleReqVO reqVO) {
        AssessTaskRiskDO assessTaskRiskDO = assessTaskRiskMapper.selectById(reqVO.getBusinessId());

        //防止业务领导审批不通过时需要设置处理人
//        if(AssessRiskObjectStateEnum.LEADER_AUDIT.getCode().equals(assessTaskRiskDO.getState())){
//            Map<String, Object> variables = new HashMap<>(10);
//            //指定下一步处理人
//            variables.put(TaskVariableEnum.ASSIGNS.getKey(), "[" + assessTaskRiskDO.getDispatcherId() + "]");
//            reqVO.setVariables(variables);
//        }

        CommonResult<TaskRespResultDTO> result = bpmTaskApi.approveResult(reqVO);
        result.checkError();

        //更新业务状态
        AssessRiskObjectStateEnum objectState = AssessRiskObjectStateEnum.valueOf(assessTaskRiskDO.getState());
        //更新业务状态
        if(ObjectUtil.isEmpty(reqVO.getResult()) || TaskResultEnum.APPROVE.getResult().equals(reqVO.getResult())){
            AssessTaskRiskDO updateDO = new AssessTaskRiskDO().setId(reqVO.getBusinessId())
                    .setState(objectState.getApproveType().getCode());
            assessTaskRiskMapper.updateById(updateDO);

            //推送到事件中心
            this.publishToEvent(updateDO);
        }else if(TaskResultEnum.REJECT.getResult().equals(reqVO.getResult())){
            AssessTaskRiskDO updateDO = new AssessTaskRiskDO().setId(reqVO.getBusinessId())
                    .setState(objectState.getRejectType().getCode());
            assessTaskRiskMapper.updateById(updateDO);

            //推送到事件中心
            this.publishToEvent(updateDO);
        }
    }

    @Override
    public Boolean validateAllAudit(Long assessTaskId) {
        List<AssessTaskRiskDO> list = assessTaskRiskMapper.selectList(new LambdaQueryWrapper<AssessTaskRiskDO>()
                .eq(AssessTaskRiskDO::getAssessTaskId, assessTaskId)
                .eq(AssessTaskRiskDO::getRiskType, RiskTypeEnum.RISK_OBJECT.getKey())
                .ne(AssessTaskRiskDO::getState, AssessRiskObjectStateEnum.CHECKED.getCode()));

        if(null != list && list.size() > 0){
            return false;
        }
        return true;
    }

    /**
     * 事件推送方法
     * 对于风险评估任务而言。只需要在创建和提交的时候通知到事件中心即可
     * @param data 数据(VO/DO/DTO)
     */
    private void publishToEvent(Object data) {
        // 推送事件
        AssessTaskEvent event = AssessTaskEvent.of(data);
        BeanUtil.copyProperties(data, event);
        event.setExtended(RiskEventTypeEnum.RISK_TASK.getSource());
        eventPublisher.publishEvent(event);
    }
}
