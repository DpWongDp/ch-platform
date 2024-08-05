package com.sn.platform.module.risk.service.casualphoto;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskResultEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.ferry.enums.ferry.NetworkModeConstants;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.*;
import com.sn.platform.module.risk.convert.casualphoto.CasualPhotoConvert;
import com.sn.platform.module.risk.convert.vulnerabilityrecord.VulnerabilityRecordConvert;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import com.sn.platform.module.risk.dal.mysql.casualphoto.CasualPhotoMapper;
import com.sn.platform.module.risk.enums.casualphoto.CasualPhotoStateEnum;
import com.sn.platform.module.risk.event.enums.RecordEventTypeEnum;
import com.sn.platform.module.risk.event.enums.RecordSourceTypeEnum;
import com.sn.platform.module.risk.event.vulberability.VulnerabilityRecordEvent;
import com.sn.platform.module.risk.service.notify.NotifyMessageService;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.bpm.enums.ErrorCodeConstants.TASK_NOT_EXISITS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.*;

/**
 * 随手拍 Service 实现类
 *
 * @author 广西文船
 */
@Slf4j
@Service
@Validated
@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public class CasualPhotoServiceImpl implements CasualPhotoService {

    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private CasualPhotoMapper casualPhotoMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private ApplicationEventPublisher publisher;
    /**
     * 网络模式
     */
    @Value("${network.mode}")
    private String networkMode;
    @Resource
    @Lazy
    private NotifyMessageService notifyMessageService;
    
    @Override
    public BaseMapperX<CasualPhotoDO> getMapper() {
        return this.casualPhotoMapper;
    }
    
    @Transactional
    @Override
    public Long createCasualPhoto(CasualPhotoCreateReqVO createReqVO) {
        // 插入
        CasualPhotoDO casualPhotoDO = CasualPhotoConvert.INSTANCE.convert(createReqVO);
        
        // 2024年4月16日: 发起人(即创建人)——》审核人(隐患类型)——》整改人——》验收人（发起人）
        // 从隐患类型获取隐患审核人信息
        Assert.notNull(casualPhotoDO.getJudgeId(), () -> ServiceExceptionUtil.exception("JudgeId 不能为空"));
        AdminUserRespDTO judgeUser = adminUserApi.getUser(casualPhotoDO.getJudgeId()).getCheckedData();
        casualPhotoDO.setJudgeId(judgeUser.getId());
        casualPhotoDO.setJudgeName(judgeUser.getNickname());
        
        // 发起人(即创建人)，验收人 = 发起人(即创建人)
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        AdminUserRespDTO loginUser = adminUserApi.getUser(loginUserId).getCheckedData();
        Assert.notNull(loginUser, () -> ServiceExceptionUtil.exception("当前登录用户信息失效"));
        casualPhotoDO.setReviewId(loginUser.getId());
        casualPhotoDO.setReviewName(loginUser.getNickname());
        casualPhotoDO.setCreator(String.valueOf(loginUser.getId()));
        
        casualPhotoMapper.insert(casualPhotoDO);
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        // 随手拍事件是在进行派单的时候才会进行创建 RecordEventTypeEnum.INSERT 事件，进行创建隐患汇总记录，这里为了通知事件中心 + NPE，声明类型为查询
        recordEvent.setEventType(RecordEventTypeEnum.QUERY);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
        
        // 返回
        return casualPhotoDO.getId();
    }
    
    @Override
    public void updateCasualPhoto(CasualPhotoUpdateReqVO updateReqVO) {
        // 校验存在
        validateCasualPhotoExists(updateReqVO.getId());
        // 更新
        CasualPhotoDO updateObj = CasualPhotoConvert.INSTANCE.convert(updateReqVO);
        casualPhotoMapper.updateById(updateObj);
        
        CasualPhotoDO casualPhotoDO = casualPhotoMapper.selectById(updateObj.getId());
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        recordEvent.setEventType(RecordEventTypeEnum.UPDATE);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
    }
    
    @Override
    public void deleteCasualPhoto(Long id) {
        // 校验存在
        CasualPhotoDO casualPhotoDO = validateCasualPhotoExists(id);
        // 删除
        casualPhotoMapper.deleteById(id);
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        recordEvent.setEventType(RecordEventTypeEnum.DELETE);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
    }
    
    private CasualPhotoDO validateCasualPhotoExists(Long id) {
        CasualPhotoDO casualPhotoDO = casualPhotoMapper.selectById(id);
        if (casualPhotoDO == null) {
            throw exception(CASUAL_PHOTO_NOT_EXISTS);
        }
        return casualPhotoDO;
    }
    
    @Override
    public CasualPhotoDO getCasualPhoto(Long id) {
        return casualPhotoMapper.selectById(id);
    }
    
    @Override
    public List<CasualPhotoDO> getCasualPhotoList(Collection<Long> ids) {
        return casualPhotoMapper.selectBatchIds(ids);
    }
    
    @Override
    public PageResult<CasualPhotoDO> getCasualPhotoPage(CasualPhotoPageReqVO pageReqVO) {
        return casualPhotoMapper.selectPage(pageReqVO);
    }
    
    @Override
    public List<CasualPhotoDO> getCasualPhotoList(CasualPhotoExportReqVO exportReqVO) {
        return casualPhotoMapper.selectList(exportReqVO);
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    @SuppressWarnings("all")
    public Boolean approveCasualPhoto(CasualPhotoUpdateReqVO updateReqVO) {
        if (StrUtil.isBlank(updateReqVO.getProcTaskId())) {
            throw exception(TASK_NOT_EXISITS, updateReqVO.getProcTaskId());
        }
        CasualPhotoDO casualPhotoDO = validateCasualPhotoExists(updateReqVO.getId());
        
        // 先判断状态是否执行成功
        CasualPhotoStateEnum currentState = CasualPhotoStateEnum.valueOf(casualPhotoDO.getState());
        // 下一个状态
        CasualPhotoStateEnum nextState = currentState.getApproveType();
        // 更新数据状态
        updateReqVO.setState(nextState.getCode());
        // 2024年4月19日: 根据状态更新对应时间 (根据未更新前的状态判断)
        if (CasualPhotoStateEnum.valueOf(casualPhotoDO.getState()).equals(CasualPhotoStateEnum.ACCEPT_WAIT)) {
            // 当前状态：待验收，填充验收日期
            updateReqVO.setReviewTime(LocalDateTimeUtil.now());
        }
        if (CasualPhotoStateEnum.valueOf(casualPhotoDO.getState()).equals(CasualPhotoStateEnum.REFORM_WAIT)) {
            // 当前状态：待整改，填充整改日期
            updateReqVO.setReformTime(LocalDateTimeUtil.now());
        }
        if (nextState.getCode() == CasualPhotoStateEnum.SUCCESS_ACCEPTED.getCode()) {
            // 下一个状态：已整改，则实际整改日期
            updateReqVO.setActualTime(LocalDateTimeUtil.now());
        }
        // 持久化
        this.updateCasualPhoto(updateReqVO);
        
        // 内网才会进行工作流程推进 +
        if (NetworkModeConstants.isNetworkOfLAN(networkMode)) {
            // 处理工作流
            CasualPhotoHandleReqVO approveReqVO = new CasualPhotoHandleReqVO();
            approveReqVO.setResult(TaskResultEnum.APPROVE.getResult());
            approveReqVO.setBusinessId(casualPhotoDO.getId());
            approveReqVO.setId(updateReqVO.getProcTaskId());
            // 判断更新后的状态
            if (CasualPhotoStateEnum.ACCEPT_WAIT.getCode() == nextState.getCode()) {
                // 通过：待整改 -> 待验收, assigns 为下一个节点的验收人
                approveReqVO.setReason(casualPhotoDO.getReviewResult());
                approveReqVO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", casualPhotoDO.getReviewId())));
            } else if (CasualPhotoStateEnum.REFORM_WAIT.getCode() == nextState.getCode()){
                // 通过：待验收 -> 已整改
                approveReqVO.setReason(casualPhotoDO.getReformResult());
                approveReqVO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", casualPhotoDO.getReformId())));
            }
            
            // 防止 NPE
            if (StrUtil.isBlank(approveReqVO.getReason())) {
                approveReqVO.setReason("同意/审批通过");
            }
            
            // 通过审批操作
            CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(approveReqVO);
            if (commonResult.isError()) {
                log.error("随后拍事件: [{}] 审核异常: [{}]", JSONObject.toJSON(approveReqVO), commonResult.getMsg());
                throw exception(CASUAL_PHOTO_PROCESS_UPDATE_FAILURE);
            }
            if (ObjectUtils.isEmpty(commonResult.getData())) {
                log.error("随后拍事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(approveReqVO), JSONObject.toJSON(commonResult));
                throw exception(CASUAL_PHOTO_PROCESS_UPDATE_RESULT_EMPTY);
            }
            TaskRespResultDTO resultData = commonResult.getData();
            // 根据业务 ID 获取数据
            casualPhotoDO = casualPhotoMapper.selectById(resultData.getBusinessKey());
            if (ObjectUtils.isEmpty(casualPhotoDO)) {
                log.error("随手拍事件不存在: [{}]", resultData.getBusinessKey());
                throw exception(CASUAL_PHOTO_NOT_EXISTS);
            }
        }
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        recordEvent.setEventType(RecordEventTypeEnum.UPDATE);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
        return Boolean.TRUE;
    }
    
    
    @Override
    @SuppressWarnings("all")
    public Boolean rejectCasualPhoto(CasualPhotoUpdateReqVO updateReqVO) {
        if (StrUtil.isBlank(updateReqVO.getProcTaskId())) {
            throw exception(TASK_NOT_EXISITS, updateReqVO.getProcTaskId());
        }
        
        CasualPhotoDO casualPhotoDO = validateCasualPhotoExists(updateReqVO.getId());
        CasualPhotoStateEnum currentState = CasualPhotoStateEnum.valueOf(casualPhotoDO.getState());
        // 设置下一个状态
        CasualPhotoStateEnum nextState = currentState.getRejectType();
        updateReqVO.setState(nextState.getCode());
        // 2024年4月19日: 根据状态更新对应时间
        if (CasualPhotoStateEnum.valueOf(casualPhotoDO.getState()).equals(CasualPhotoStateEnum.ACCEPT_WAIT)) {
            updateReqVO.setReviewTime(LocalDateTimeUtil.now());
        }
        // 更新随手拍信息
        updateCasualPhoto(updateReqVO);
        
        // 如果是 LAN 模式则按正常进行， WAN 没有工作流程
        if (NetworkModeConstants.isNetworkOfLAN(networkMode)) {
            CasualPhotoHandleReqVO approveReqVO = new CasualPhotoHandleReqVO();
            approveReqVO.setResult(TaskResultEnum.REJECT.getResult());
            approveReqVO.setBusinessId(casualPhotoDO.getId());
            approveReqVO.setId(updateReqVO.getProcTaskId());
            
            // 判断更新后的状态
            if (CasualPhotoStateEnum.REFORM_WAIT.getCode() == nextState.getCode()){
                // 不通过: 待验收 -> 待整改, assigns 为下一个节点审核人
                approveReqVO.setReason(casualPhotoDO.getReformResult());
                approveReqVO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", casualPhotoDO.getReformId())));
            }
            
            // 防止 NPE
            if (StrUtil.isBlank(approveReqVO.getReason())) {
                approveReqVO.setReason("拒绝/审核不通过");
            }
            
            // 通过审批操作
            CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.rejectResult(approveReqVO);
            commonResult.checkError();
            TaskRespResultDTO resultData = commonResult.getData();
            // 根据业务 ID 获取数据
            casualPhotoDO = casualPhotoMapper.selectById(resultData.getBusinessKey());
            if (ObjectUtils.isEmpty(casualPhotoDO)) {
                log.error("随手拍事件不存在: [{}]", resultData.getBusinessKey());
                throw exception(CASUAL_PHOTO_NOT_EXISTS);
            }
        }
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        recordEvent.setEventType(RecordEventTypeEnum.UPDATE);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
        return Boolean.TRUE;
    }
    
    @Override
    public Boolean dispatcherCasualPhoto(CasualPhotoUpdateReqVO updateReqVO) {
        // 校验存在
        CasualPhotoDO casualPhotoDO = validateCasualPhotoExists(updateReqVO.getId());
        
        // 只有隐患审核人才能派单
        if (!Objects.equals(SecurityFrameworkUtils.getLoginUserId(), casualPhotoDO.getJudgeId())) {
            if (log.isDebugEnabled()) {
                log.info("派单失败，id={} : {}", casualPhotoDO.getId(), CASUAL_PHOTO_IS_NOT_JUDGE_MAN.getMsg());
            }
            throw exception(CASUAL_PHOTO_IS_NOT_JUDGE_MAN);
        }
        
        // 更新
        CasualPhotoDO updateObj = CasualPhotoConvert.INSTANCE.convert(updateReqVO);
        CasualPhotoStateEnum casualPhotoStateEnum = CasualPhotoStateEnum.valueOf(casualPhotoDO.getState());
        if (!casualPhotoStateEnum.equals(CasualPhotoStateEnum.JUDGING)) {
            throw exception(CASUAL_PHOTO_PROCESS_CANNOT_UPDATE);
        }
        updateObj.setState(casualPhotoStateEnum.getApproveType().getCode());
        casualPhotoMapper.updateById(updateObj);
        
        // 只有内网才会有工作流程
        if (NetworkModeConstants.isNetworkOfLAN(networkMode)) {
            // 创建工作流
            Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
            Assert.notNull(loginUserId, () -> ServiceExceptionUtil.exception(CASUAL_PHOTO_USER_NOT_EXISTS.getMsg()));
            BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
            processInstanceCreateReqDTO.setBusinessKey(String.valueOf(updateObj.getId()));
            processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.RISK_CASUAL_PHOTO_PROC.getKey());
            processInstanceCreateReqDTO.setVariables(
                    // 创建工作流时，第一个审批人为整改人
                    MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", updateObj.getReformId()))
            );
            
            CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(loginUserId, processInstanceCreateReqDTO);
            if (rpcResult.isError()) {
                log.error("随手拍任务ID:[{}] - [{}] 创建工作流失败: [{}]", updateObj.getId(), updateObj.getName(), rpcResult.getMsg());
                throw exception(CASUAL_PHOTO_PROCESS_CREATE_FAILURE);
            }
            // 更新工作流实例ID
            String processInstanceId = rpcResult.getData();
            updateObj.setProcessInstanceId(processInstanceId);
            casualPhotoMapper.updateById(updateObj);
            
            if (log.isDebugEnabled()) {
                log.info("casualPhoto ID is [{}], processInstance ID is [{}]", updateObj.getId(), processInstanceId);
            }
            casualPhotoDO = validateCasualPhotoExists(updateObj.getId());
        }
        
        // 发送站内信
        notifyMessageService.sendCasualPhotoMessage(casualPhotoDO.getId(), casualPhotoDO.getName());
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        recordEvent.setEventType(RecordEventTypeEnum.CREATE);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
        return Boolean.TRUE;
    }
    
    @Override
    public Boolean refuteCasualPhoto(Long id) {
        // 根据业务 ID 获取数据
        CasualPhotoDO casualPhotoDO = validateCasualPhotoExists(id);
        
        // 只有隐患审核人才能驳回
        if (ObjectUtil.notEqual(SecurityFrameworkUtils.getLoginUserId(), casualPhotoDO.getJudgeId())) {
            if (log.isDebugEnabled()) {
                log.info("驳回失败，id={} : {}", casualPhotoDO.getId(), CASUAL_PHOTO_IS_NOT_JUDGE_MAN.getMsg());
            }
            throw exception(CASUAL_PHOTO_IS_NOT_JUDGE_MAN);
        }
        
        CasualPhotoStateEnum casualPhotoStateEnum = CasualPhotoStateEnum.valueOf(casualPhotoDO.getState());
        if (ObjectUtil.notEqual(casualPhotoStateEnum, CasualPhotoStateEnum.JUDGING)) {
            throw exception(CASUAL_PHOTO_PROCESS_CANNOT_UPDATE);
        }
        casualPhotoDO.setState(casualPhotoStateEnum.getRejectType().getCode());
        casualPhotoMapper.updateById(casualPhotoDO);
        
        // 发布事件
        VulnerabilityRecordEvent recordEvent = VulnerabilityRecordConvert.INSTANCE.convert(casualPhotoDO);
        // 进行当前步骤时候，隐患汇总记录不存在，这里为了通知事件中心 + NPE，声明类型为查询
        recordEvent.setEventType(RecordEventTypeEnum.QUERY);
        recordEvent.setSource(RecordSourceTypeEnum.CASUAL_PHOTO.getSource());
        recordEvent.setState(casualPhotoDO.getState());
        publisher.publishEvent(recordEvent);
        
        return Boolean.TRUE;
    }
    
    
}
