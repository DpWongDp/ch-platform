package com.sn.platform.module.security.service.eventalarm;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmPageReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.OrderHandleReqVO;
import com.sn.platform.module.security.dal.dataobject.eventalarm.EventAlarmDO;
import com.sn.platform.module.security.dal.mysql.eventalarm.EventAlarmMapper;
import com.sn.platform.module.security.enums.alarm.AlarmHandleResultEnum;
import com.sn.platform.module.security.enums.alarm.EventAlarmStatusEnum;
import com.sn.platform.module.security.enums.security.AlarmOrderGenEnum;
import com.sn.platform.module.security.enums.security.AlarmOrderStatusEnum;
import groovy.lang.Tuple3;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.core.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.getTimestamp;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.EVENT_ALARM_NOT_EXISTS;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.EVENT_ALARM_NOT_EXISTS_IN_COLLECTIONS;

/**
 * 安全管理告警 Service 实现类
 *
 * @author 系统管理员
 */
@Slf4j
@Service
@Validated
public class EventAlarmServiceImpl extends ServiceImpl<EventAlarmMapper, EventAlarmDO> implements EventAlarmService {

    @Resource
    private EventAlarmMapper eventAlarmMapper;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
    @Resource
    private BpmTaskApi bpmTaskApi;

    @Override
    public String createEventAlarm(EventAlarmSaveReqVO createReqVO) {
        // 插入
        EventAlarmDO eventAlarm = BeanUtils.toBean(createReqVO, EventAlarmDO.class);
        // 填充必要字段
        eventAlarm.setAlarmTime(Optional.ofNullable(createReqVO.getAlarmTime()).orElse(LocalDateTimeUtils.now()));
        eventAlarm.setStatus(EventAlarmStatusEnum.confirmed.getCode());
        eventAlarm.setIsOrder(0);
        eventAlarm.setIsFalse(1);
        eventAlarmMapper.insert(eventAlarm);
        // 返回
        return eventAlarm.getId();
    }

    @Override
    public void updateEventAlarm(EventAlarmSaveReqVO updateReqVO) {
        // 校验存在
        validateEventAlarmExists(updateReqVO.getId());
        // 更新
        EventAlarmDO updateObj = BeanUtils.toBean(updateReqVO, EventAlarmDO.class);
        eventAlarmMapper.updateById(updateObj);
    }

    @Override
    public void deleteEventAlarm(String id) {
        // 校验存在
        validateEventAlarmExists(id);
        // 删除
        eventAlarmMapper.deleteById(id);
    }

    private EventAlarmDO validateEventAlarmExists(String id) {
        EventAlarmDO eventAlarmDO = eventAlarmMapper.selectById(id);
        if (eventAlarmDO == null) {
            throw exception(EVENT_ALARM_NOT_EXISTS);
        }
        return eventAlarmDO;
    }

    @Override
    public EventAlarmDO getEventAlarm(String id) {
        return eventAlarmMapper.selectById(id);
    }

    @Override
    public PageResult<EventAlarmDO> getEventAlarmPage(EventAlarmPageReqVO pageReqVO) {
        return eventAlarmMapper.selectPage(pageReqVO);
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean markAsMistake(Collection<String> ids, String suggest) {
        Assert.notEmpty(ids, EVENT_ALARM_NOT_EXISTS.getMsg());
        List<EventAlarmDO> eventAlarmDOList = list(Wrappers.<EventAlarmDO>lambdaUpdate().in(EventAlarmDO::getId, ids)
                .eq(EventAlarmDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode()));
        Assert.notEmpty(eventAlarmDOList, EVENT_ALARM_NOT_EXISTS_IN_COLLECTIONS.getMsg());
        if (CollectionUtil.size(eventAlarmDOList) != CollectionUtil.size(ids)) {
            log.warn("[markAsMistake] {} :[{}]", EVENT_ALARM_NOT_EXISTS.getMsg(),
                    CollectionUtil.subtract(ids, CollectionUtil.map(eventAlarmDOList, EventAlarmDO::getId, true)));
            throw ServiceExceptionUtil.exception(EVENT_ALARM_NOT_EXISTS);
        }
        return update(
                Wrappers.<EventAlarmDO>lambdaUpdate()
                        .in(EventAlarmDO::getId, ids)
                        .eq(EventAlarmDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode())
                        .set(EventAlarmDO::getStatus, EventAlarmStatusEnum.confirmed.getCode())
                        .set(EventAlarmDO::getHandleResult, AlarmHandleResultEnum.systemMistake.getCode())
                        .set(EventAlarmDO::getHandleSuggestion, suggest)
        );
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean cancelAlarmRecord(Collection<String> ids, String suggest) {
        Assert.notEmpty(ids, EVENT_ALARM_NOT_EXISTS.getMsg());
        List<EventAlarmDO> eventAlarmDOList = list(Wrappers.<EventAlarmDO>lambdaUpdate().in(EventAlarmDO::getId, ids)
                .eq(EventAlarmDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode()));
        Assert.notEmpty(eventAlarmDOList, EVENT_ALARM_NOT_EXISTS_IN_COLLECTIONS.getMsg());
        if (CollectionUtil.size(eventAlarmDOList) != CollectionUtil.size(ids)) {
            log.warn("[cancelAlarmRecord] {} :[{}]", EVENT_ALARM_NOT_EXISTS.getMsg(),
                    CollectionUtil.subtract(ids, CollectionUtil.map(eventAlarmDOList, EventAlarmDO::getId, true)));
            throw ServiceExceptionUtil.exception(EVENT_ALARM_NOT_EXISTS);
        }
        return update(
                Wrappers.<EventAlarmDO>lambdaUpdate()
                        .in(EventAlarmDO::getId, ids)
                        .eq(EventAlarmDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode())
                        .set(EventAlarmDO::getStatus, EventAlarmStatusEnum.confirmed.getCode())
                        .set(EventAlarmDO::getHandleResult, AlarmHandleResultEnum.manualCancel.getCode())
                        .set(EventAlarmDO::getHandleSuggestion, suggest)
        );
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean sendAlarmOrder(Collection<String> ids, String suggest, Long userId, String mobile) {
        Assert.notEmpty(ids, EVENT_ALARM_NOT_EXISTS.getMsg());
        List<EventAlarmDO> eventAlarmDOList = list(Wrappers.<EventAlarmDO>lambdaUpdate().in(EventAlarmDO::getId, ids)
                .eq(EventAlarmDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode()));
        Assert.notEmpty(eventAlarmDOList, EVENT_ALARM_NOT_EXISTS_IN_COLLECTIONS.getMsg());
        if (CollectionUtil.size(eventAlarmDOList) != CollectionUtil.size(ids)) {
            log.warn("[sendAlarmOrder] {} :[{}]", EVENT_ALARM_NOT_EXISTS.getMsg(),
                    CollectionUtil.subtract(ids, CollectionUtil.map(eventAlarmDOList, EventAlarmDO::getId, true)));
            throw ServiceExceptionUtil.exception(EVENT_ALARM_NOT_EXISTS);
        }
        // 派单，可能需要引入工作流
        return Flux.fromIterable(eventAlarmDOList)
                .publishOn(Schedulers.boundedElastic())
                .flatMap(alarm -> {
                    BpmProcessInstanceCreateReqDTO createReqDTO = BpmProcessInstanceCreateReqDTO.of()
                                    .setBusinessKey(alarm.getId())
                                    .setProcessDefinitionKey(ProcessKeyEnum.ALARM_EVENT_TO_ORDER_RECORD.getKey())
                                    .setVariables(Map.of(TaskVariableEnum.ASSIGNS.getKey(), userId));
                    // 调用流程实力获取 processInstanceId
                    return Mono.fromCallable(() -> {
                        String processInstanceId = bpmProcessInstanceApi.createProcessInstance(createReqDTO).getCheckedData();
                        return Tuple3.tuple(createReqDTO.getBusinessKey(), processInstanceId, alarm.getAlarmDesc());
                    });
                })
                .map(tp3 -> getEventAlarmDOLambdaUpdateWrapper(suggest, userId, mobile, tp3))
                .flatMap(wrapper -> Mono.fromCallable(() -> update(wrapper)))
                .reduce((v1, v2) -> v1 && v2)
                .onErrorResume(err -> Mono.error(ServiceExceptionUtil.exception("创建工作流失败: {}", err.getLocalizedMessage())))
                .block();
    }
    
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean submitAlarmEventOrder(OrderHandleReqVO handleReqDTO) {
        EventAlarmDO eventAlarmDO = validateEventAlarmExists(handleReqDTO.getBusinessId());
        Assert.notNull(eventAlarmDO, EVENT_ALARM_NOT_EXISTS.getMsg());
        BpmTaskHandleReqDTO bpmTaskHandleReqDTO = handleReqDTO.getBpmTaskHandleReqDTO();
        TaskRespResultDTO resultDTO = bpmTaskApi.approveResult(bpmTaskHandleReqDTO).getCheckedData();
        if (ObjectUtil.isNull(resultDTO) || !resultDTO.isSuccess()) {
            // 结果为空 or 未成功
            log.error("[submitAlarmEventOrder] 工单处理失败");
            throw ServiceExceptionUtil.exception("工单处理失败");
        }
        LocalDateTime orderEndTime = LocalDateTimeUtils.now();
        eventAlarmDO.setOrderEndTime(orderEndTime);
        // 是否解决(1是，0否)
        eventAlarmDO.setOrderStatus(1);
        Optional.ofNullable(handleReqDTO.getOrderAttach()).ifPresent(eventAlarmDO::setOrderAttach);
        Optional.ofNullable(handleReqDTO.getOrderRemarks()).ifPresent(eventAlarmDO::setOrderRemarks);
        Optional.ofNullable(eventAlarmDO.getOrderStartTime()).ifPresent(time ->
                eventAlarmDO.setOrderUsage(getTimestamp(orderEndTime) - getTimestamp(time)));
        return updateById(eventAlarmDO);
    }
    
    private static LambdaUpdateWrapper<EventAlarmDO> getEventAlarmDOLambdaUpdateWrapper(
            String suggest, Long userId, String mobile, Tuple3<String, String, String> tp3) {
        String alarmEventId = tp3.getV1();
        String procId = tp3.getV2();
        String alarmDescription = tp3.getV3();
        return Wrappers.<EventAlarmDO>lambdaUpdate()
                .eq(EventAlarmDO::getId, alarmEventId)
                .eq(EventAlarmDO::getStatus, EventAlarmStatusEnum.unconfirmed.getCode())
                .set(EventAlarmDO::getStatus, EventAlarmStatusEnum.confirmed.getCode())
                .set(EventAlarmDO::getHandleResult, AlarmHandleResultEnum.manualDelivery.getCode())
                .set(EventAlarmDO::getIsOrder, AlarmOrderGenEnum.YES.getValue())
                .set(EventAlarmDO::getHandleSuggestion, suggest)
                .set(EventAlarmDO::getHandlerId, userId)
                .set(EventAlarmDO::getHandlerMobile, mobile)
                .set(EventAlarmDO::getFlowId, procId)
                .set(EventAlarmDO::getOrderName,alarmDescription)
                .set(EventAlarmDO::getOrderStatus, AlarmOrderStatusEnum.PROCESSING.getCode())
                .set(EventAlarmDO::getOrderCode, "GJGD" + LocalDateTimeUtil.now())
                .set(EventAlarmDO::getOrderStartTime, LocalDateTimeUtil.now());
    }
    
    @Override
    public List<EventAlarmDO> getAllEventAlarmList(EventAlarmPageReqVO pageReqVO) {
        return eventAlarmMapper.selectAllList(pageReqVO);
    }

}