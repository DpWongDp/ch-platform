package com.sn.platform.module.security.mq.consumer.alarm;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.security.enums.alarm.EventAlarmStatusEnum;
import com.sn.platform.module.security.service.eventalarm.EventAlarmService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

/**
 * <h1>告警规则消费者</h1>
 * @author laona
 * @since 2024-10-14
 */
@Slf4j
@Component
@RequiredArgsConstructor
@RocketMQMessageListener(
        topic = "kxc_tp_rule_message_result",
        consumerGroup = "kxc_tp_rule_message_result_group",
        maxReconsumeTimes = 1,
        consumeTimeout = 30L
)
public class RuleAlarmMessageConsumer implements RocketMQListener<RuleAlarmMessageDTO> {
    
    private final EventAlarmService eventAlarmService;
    
    // @Override
    // public void accept(Message<RuleAlarmMessageDTO> message) {
    //     RuleAlarmMessageDTO ruleAlarmMessageDTO = message.getPayload();
    //     if (ObjectUtil.isNull(ruleAlarmMessageDTO)) {
    //         log.warn("[RuleAlarmMessageConsumer] 没有消息内容, msgId: [{}]", message.getHeaders());
    //         return;
    //     }
    //     if (log.isDebugEnabled()) {
    //         log.debug("[RuleAlarmMessageConsumer] message ruleAlarmMessageDTO: [{}]", ruleAlarmMessageDTO);
    //     }
    //     EventAlarmSaveReqVO createReqVO = convert(ruleAlarmMessageDTO);
    //     String recordId = eventAlarmService.createEventAlarm(createReqVO);
    //     if (log.isDebugEnabled()) {
    //         log.debug("[RuleAlarmMessageConsumer] generated alarmEvent recordId: [{}]", recordId);
    //     }
    // }
    
    private EventAlarmSaveReqVO convert(RuleAlarmMessageDTO source) {
        EventAlarmSaveReqVO eventAlarmSaveReqVO = BeanUtil.copyProperties(source, EventAlarmSaveReqVO.class);
        eventAlarmSaveReqVO.setStatus(EventAlarmStatusEnum.unconfirmed.getCode());
        eventAlarmSaveReqVO.setIsOrder(0);
        eventAlarmSaveReqVO.setIsFalse(1);
        return eventAlarmSaveReqVO;
    }
    
    @Override
    public void onMessage(RuleAlarmMessageDTO message) {
        // RuleAlarmMessageDTO ruleAlarmMessageDTO = message.getPayload();
        if (ObjectUtil.isNull(message)) {
            log.warn("[RuleAlarmMessageConsumer] 没有消息内容, msgId: [{}]", message);
            return;
        }
        if (log.isDebugEnabled()) {
            log.debug("[RuleAlarmMessageConsumer] message ruleAlarmMessageDTO: [{}]", message);
        }
        EventAlarmSaveReqVO createReqVO = convert(message);
        String recordId = eventAlarmService.createEventAlarm(createReqVO);
        if (log.isDebugEnabled()) {
            log.debug("[RuleAlarmMessageConsumer] generated alarmEvent recordId: [{}]", recordId);
        }
    }
}
