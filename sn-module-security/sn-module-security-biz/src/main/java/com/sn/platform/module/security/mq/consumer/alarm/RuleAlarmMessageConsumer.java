package com.sn.platform.module.security.mq.consumer.alarm;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import com.sn.platform.module.security.controller.admin.eventalarm.vo.EventAlarmSaveReqVO;
import com.sn.platform.module.security.service.eventalarm.EventAlarmService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * <h1>告警规则消费者</h1>
 * @author laona
 * @since 2024-10-14
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RuleAlarmMessageConsumer implements Consumer<Message<RuleAlarmMessageDTO>> {
    
    private final EventAlarmService eventAlarmService;
    
    @Override
    public void accept(Message<RuleAlarmMessageDTO> message) {
        RuleAlarmMessageDTO ruleAlarmMessageDTO = message.getPayload();
        if (ObjectUtil.isNull(ruleAlarmMessageDTO)) {
            log.warn("[RuleAlarmMessageConsumer] 没有消息内容, msgId: [{}]", message.getHeaders());
            return;
        }
        if (log.isDebugEnabled()) {
            log.debug("[RuleAlarmMessageConsumer] message ruleAlarmMessageDTO: [{}]", ruleAlarmMessageDTO);
        }
        EventAlarmSaveReqVO createReqVO = convert(ruleAlarmMessageDTO);
        String recordId = eventAlarmService.createEventAlarm(createReqVO);
        if (log.isDebugEnabled()) {
            log.debug("[RuleAlarmMessageConsumer] generated alarmEvent recordId: [{}]", recordId);
        }
    }
    
    private EventAlarmSaveReqVO convert(RuleAlarmMessageDTO source) {
        return BeanUtil.copyProperties(source, EventAlarmSaveReqVO.class);
    }
}
