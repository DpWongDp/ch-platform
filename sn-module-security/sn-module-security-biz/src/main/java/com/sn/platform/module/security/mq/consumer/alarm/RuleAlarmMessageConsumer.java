package com.sn.platform.module.security.mq.consumer.alarm;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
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
    
    private final AlarmRecordService alarmRecordService;
    
    @Override
    public void onMessage(RuleAlarmMessageDTO message) {
        if (ObjectUtil.isNull(message)) {
            log.warn("[RuleAlarmMessageConsumer] 没有消息内容, msgId: [{}]", message);
            return;
        }
        log.debug("[RuleAlarmMessageConsumer] message ruleAlarmMessageDTO: [{}]", message);
        // mock tenant id
        TenantContextHolder.setTenantId(message.getTenantId());
        AlarmRecordSaveReqVO recordSaveReqVO = convert(message);
        String recordId = alarmRecordService.createAlarmRecord(recordSaveReqVO);
        log.debug("[RuleAlarmMessageConsumer] generated AlarmRecordSaveReqVO recordId: [{}]", recordId);
    }
    
    private AlarmRecordSaveReqVO convert(RuleAlarmMessageDTO source) {
        AlarmRecordSaveReqVO recordSaveReqVO = BeanUtil.copyProperties(source, AlarmRecordSaveReqVO.class);
        // recordSaveReqVO.setAlarmName(source.getAlarmName());
        // recordSaveReqVO.setDeviceSpace(source.getDeviceSpace());
        // recordSaveReqVO.setDeviceSpaceId(source.getDeviceSpaceId());
        recordSaveReqVO.setAlarmRule(source.getAlarmName());
        // recordSaveReqVO.setRuleId(source.getRuleId());
        return recordSaveReqVO;
    }
}
