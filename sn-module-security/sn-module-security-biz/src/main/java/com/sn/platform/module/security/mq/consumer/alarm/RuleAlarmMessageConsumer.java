package com.sn.platform.module.security.mq.consumer.alarm;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.util.collection.CollectionUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordHandleReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordPageReqVO;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Consumer;

/**
 * <h1>告警规则消费者</h1>
 *
 * @author laona
 * @since 2024-10-14
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RuleAlarmMessageConsumer implements Consumer<Message<RuleAlarmMessageDTO>> {

    private final AlarmRecordService alarmRecordService;

    @Override
    public void accept(Message<RuleAlarmMessageDTO> messagePacket) {
        RuleAlarmMessageDTO message = messagePacket.getPayload();
        if (ObjectUtil.isNull(message)) {
            log.error("[RuleAlarmMessageConsumer] 没有消息内容, msgId: [{}]", message);
            return;
        }
        if (ObjectUtil.isNull(message.getTenantId())) {
            log.error("[RuleAlarmMessageConsumer] 当前 MQ 推动告警记录处理消息没有携带租户信息, msgId: [{}]",
                    messagePacket.getHeaders().getId());
            return;
        }
        TenantUtils.execute(message.getTenantId(), () -> {
            // 消警逻辑
            if (message.getAutoCancel()) {
                List<AlarmRecordDO> alarmRecordDOS = alarmRecordService.getAllAlarmRecordList(
                        new AlarmRecordPageReqVO()
                                .setDeviceId(message.getDeviceId())
                                .setRuleId(message.getRuleId())
                                .setRuleType(message.getRuleType())
                                .setStatus(0)
                );
                if (ObjectUtil.isEmpty(alarmRecordDOS)) {
                    log.warn("[RuleAlarmMessageConsumer] 当前设备({})没有可以进行消警的数据, 告警规则: [{}]"
                            , message.getDeviceId(), message.getRuleId());
                    return;
                }
                // 数据ID
                alarmRecordDOS.forEach(record -> {
                    record.setHandleResult(1);
                    record.setHandleSuggestion("系统自动消警");
                    record.setHandleTime(LocalDateTime.now());
                    record.setStatus(1);
                });
                alarmRecordService.updateBatchById(alarmRecordDOS);
                log.info("[RuleAlarmMessageConsumer] deviceId: [{}], ruleId: [{}], 一共消警 [{}] 条数据",
                        message.getDeviceId(), message.getRuleId(), CollUtil.size(alarmRecordDOS));
                return;
            }
            AlarmRecordSaveReqVO recordSaveReqVO = convert(message);
            String recordId = alarmRecordService.createAlarmRecord(recordSaveReqVO);
            log.info("[RuleAlarmMessageConsumer] 创建告警记录 Id: [{}]", recordId);
        });
    }

    private AlarmRecordSaveReqVO convert(RuleAlarmMessageDTO source) {
        AlarmRecordSaveReqVO recordSaveReqVO = BeanUtil.copyProperties(source, AlarmRecordSaveReqVO.class);
        recordSaveReqVO.setAlarmRule(source.getAlarmName());
        return recordSaveReqVO;
    }
}
