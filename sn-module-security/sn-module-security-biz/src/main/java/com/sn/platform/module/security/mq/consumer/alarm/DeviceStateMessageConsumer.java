package com.sn.platform.module.security.mq.consumer.alarm;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.util.TenantUtils;
import com.sn.platform.module.security.api.alarm.message.DeviceStateMessage;
import com.sn.platform.module.security.controller.admin.alarmrecord.vo.AlarmRecordSaveReqVO;
import com.sn.platform.module.security.dal.dataobject.alarmrecord.AlarmRecordDO;
import com.sn.platform.module.security.enums.alarmrecord.AlarmRecordStatusEnum;
import com.sn.platform.module.security.service.alarmrecord.AlarmRecordService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

/**
 * <h1>设备状态消息消费者</h1>
 *
 * @author laona
 * @since 2025/2/27
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DeviceStateMessageConsumer implements Consumer<Message<DeviceStateMessage>> {

    private final AlarmRecordService alarmRecordService;
    private final RedisUtil redisUtil;

    @Override
    public void accept(Message<DeviceStateMessage> stateMessageMessage) {
        DeviceStateMessage message = stateMessageMessage.getPayload();
        if (ObjectUtil.isNull(message)) {
            return;
        }
        Long tenantId = message.getTenantId();
        try {
            switch (message.getMessageType()) {
                case alarm -> TenantUtils.execute(tenantId, () -> createAlarmRecord(message));
                case cancel -> TenantUtils.execute(tenantId, () -> cancelAlarmRecord(message));
                default -> log.warn("[DeviceStateMessageConsumer] 租户({})未知设备类型数据: [{}]",
                        tenantId, JSONUtil.toJsonStr(message));
            }
        } catch (Exception e) {
            String HEADERS_TOPIC_KEY = "rocketmq_TOPIC";
            log.error("[DeviceStateMessageConsumer] 消息处理失败 topic: [{}], messageId: [{}]",
                    stateMessageMessage.getHeaders().get(HEADERS_TOPIC_KEY), stateMessageMessage.getHeaders().getId(), e);
        }
    }

    /**
     * 消除设备离线告警数据
     */
    private void cancelAlarmRecord(DeviceStateMessage message) {
        AlarmRecordDO alarmRecordDO = alarmRecordService.getOne(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .eq(AlarmRecordDO::getDeviceId, message.getDeviceId())
                        .eq(AlarmRecordDO::getAlarmType, 4)
                        .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode())
                        .eq(AlarmRecordDO::getDeleted, 0)
        );
        if (ObjectUtil.isNull(alarmRecordDO)) {
            log.debug("[DeviceStateMessageConsumer] 不存存在未未确认的设备(id={})离线数据，不需要对离线告警数据进行消除警报",
                    message.getDeviceId());
            return;
        }
        alarmRecordDO.setStatus(AlarmRecordStatusEnum.confirmed.getCode());
        // 自动消警
        alarmRecordDO.setHandleResult(1);
        alarmRecordService.updateById(alarmRecordDO);
    }

    /**
     * 创建告警数据
     */
    private void createAlarmRecord(DeviceStateMessage message) {
        if(redisUtil.hasKey("alarm_device:"+message.getDeviceId())){
            return;
        }
        AlarmRecordDO alarmRecordDO = alarmRecordService.getOne(
                Wrappers.<AlarmRecordDO>lambdaQuery()
                        .eq(AlarmRecordDO::getDeviceId, message.getDeviceId())
                        .eq(AlarmRecordDO::getAlarmType, 4)
                        .eq(AlarmRecordDO::getStatus, AlarmRecordStatusEnum.unconfirmed.getCode())
                        .eq(AlarmRecordDO::getDeleted, 0)
        );
        if (ObjectUtil.isNotNull(alarmRecordDO)) {
            log.debug("[DeviceStateMessageConsumer] 存在未未确认的设备离线数据(id={})，不需要再存储设备({})离线告警数据",
                    alarmRecordDO.getId(), message.getDeviceId());
            return;
        }
        AlarmRecordSaveReqVO createReqVO = BeanUtil.copyProperties(message, AlarmRecordSaveReqVO.class);
        // 设备离线告警类型
        createReqVO.setAlarmType(4);
        // 通知
        createReqVO.setAlarmLevel(4);
        createReqVO.setStatus(AlarmRecordStatusEnum.unconfirmed.getCode());
        createReqVO.setAlarmDesc(message.getAlarmName());
        createReqVO.setAlarmTime(LocalDateTimeUtils.now());
        alarmRecordService.createAlarmRecord(createReqVO);
    }

}
