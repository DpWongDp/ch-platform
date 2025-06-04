package com.sn.platform.module.security.service.alarmorder;

import cn.hutool.core.lang.UUID;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderRespVO;
import com.sn.platform.module.security.controller.admin.alarmorder.vo.AlarmOrderSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmorder.AlarmOrderDO;
import com.sn.platform.module.security.dal.mysql.alarmorder.AlarmOrderMapper;
import com.sn.platform.module.security.enums.alarmorder.AlarmOrderStateEnum;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
import com.sn.platform.module.security.utils.IdGenerateUtil;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_ORDER_EXISTS;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.ALARM_ORDER_NOT_EXISTS;

/**
 * 告警工单 Service 实现类
 *
 * @author 京广超管
 */
@Service
@Validated
public class AlarmOrderServiceImpl extends ServiceImpl<AlarmOrderMapper, AlarmOrderDO> implements AlarmOrderService {

    private final AlarmOrderMapper alarmOrderMapper;
    private final BpmInstanceBizApi bpmInstanceBizApi;
    private final BpmTaskApi bpmTaskApi;
    private final AlarmRecordService alarmRecordService;

    public AlarmOrderServiceImpl(AlarmOrderMapper alarmOrderMapper, BpmInstanceBizApi bpmInstanceBizApi,
                                 BpmTaskApi bpmTaskApi,@Lazy AlarmRecordService alarmRecordService) {
        this.alarmOrderMapper = alarmOrderMapper;
        this.bpmInstanceBizApi = bpmInstanceBizApi;
        this.bpmTaskApi = bpmTaskApi;
        this.alarmRecordService = alarmRecordService;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createAlarmOrder(AlarmOrderSaveReqVO createReqVO) {
        AlarmOrderDO alarmOrderDO = alarmOrderMapper.selectOne(Wrappers.<AlarmOrderDO>lambdaQuery()
                .eq(AlarmOrderDO::getAlarmRecordId, createReqVO.getAlarmRecordId()));
        if(ObjectUtil.isNotNull(alarmOrderDO)){
            throw exception(ALARM_ORDER_EXISTS);
        }

        // 插入
        AlarmOrderDO alarmOrder = BeanUtils.toBean(createReqVO, AlarmOrderDO.class);
        alarmOrder.setId(UUID.randomUUID().toString());
        alarmOrder.setCode(IdGenerateUtil.generateAlarmCode());
        alarmOrderMapper.insert(alarmOrder);

        // 生成工作流
        String instanceId = bpmInstanceBizApi.createProcessInstance(
                new BpmProcessInstanceCreateReqDTO()
                        .setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]",
                                alarmOrder.getHandlerId())))
                        .setProcessDefinitionKey(ProcessKeyEnum.ALARM_EVENT_TO_ORDER_RECORD.getKey())
                        .setBusinessKey(alarmOrder.getId())
        ).getCheckedData();
        alarmOrder.setInstanceId(instanceId);
        alarmOrder.setState(AlarmOrderStateEnum.HANDLING.getCode());
        alarmOrderMapper.updateById(alarmOrder);
        // 返回
        return alarmOrder.getId();
    }

    @Override
    public void updateAlarmOrder(AlarmOrderSaveReqVO updateReqVO) {
        // 校验存在
        validateAlarmOrderExists(updateReqVO.getId());
        // 更新
        AlarmOrderDO updateObj = BeanUtils.toBean(updateReqVO, AlarmOrderDO.class);
        alarmOrderMapper.updateById(updateObj);
    }

    @Override
    public Boolean approve(AlarmOrderHandleReqVO reqVO) {
        // 处理流程
        TaskRespResultDTO taskResult = bpmTaskApi.approveResult(reqVO).getCheckedData();
        // 更新业务信息
        AlarmOrderDO alarmOrderDO = alarmOrderMapper.selectById(reqVO.getBusinessId());
        AlarmOrderStateEnum state = AlarmOrderStateEnum.valueOf(alarmOrderDO.getState());

        AlarmOrderDO updateOrderDO = new AlarmOrderDO();
        updateOrderDO.setId(reqVO.getBusinessId());
        updateOrderDO.setState(taskResult.isSuccess() ? state.getApproveType().getCode() :
                state.getRejectType().getCode());
        updateOrderDO.setFileUrl(reqVO.getFileUrl());
        updateOrderDO.setSolve(reqVO.getSolve());
        updateOrderDO.setRemarks(reqVO.getReason());
        if (ObjectUtil.equal(AlarmOrderStateEnum.HANDLED.getCode(), updateOrderDO.getState())) {
            // 计算耗时
            Optional.ofNullable(alarmOrderDO.getCreateTime())
                    .map(LocalDateTimeUtils::getTimestamp)
                    .ifPresent(started -> updateOrderDO.setCostTime(
                            LocalDateTimeUtils.getTimestamp(LocalDateTimeUtils.now()) - started
                    ));
        }
        alarmOrderMapper.updateById(updateOrderDO);
        return true;
    }

    @Override
    public void deleteAlarmOrder(String id) {
        // 校验存在
        validateAlarmOrderExists(id);
        // 删除
        alarmOrderMapper.deleteById(id);
    }

    private AlarmOrderDO validateAlarmOrderExists(String id) {
        var entity = alarmOrderMapper.selectById(id);
        if (entity == null) {
            throw exception(ALARM_ORDER_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public AlarmOrderRespVO getAlarmOrder(String id) {
        AlarmOrderDO alarmOrder = alarmOrderMapper.selectById(id);
        AlarmOrderRespVO respVO = BeanUtils.toBean(alarmOrder, AlarmOrderRespVO.class);
        respVO.setAlarmRecordRespVO(alarmRecordService.getAlarmRecord(alarmOrder.getAlarmRecordId()));
        return respVO;
    }

    @Override
    public PageResult<AlarmOrderDO> getAlarmOrderPage(AlarmOrderPageReqVO pageReqVO) {
        return alarmOrderMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AlarmOrderDO> getAllAlarmOrderList(AlarmOrderPageReqVO pageReqVO) {
        return alarmOrderMapper.selectAllList(pageReqVO);
    }

    @Override
    public List<AlarmOrderDO> getUnfinishedAlarmOrderList() {
        return alarmOrderMapper.selectUnfinishedOrder();
    }
}