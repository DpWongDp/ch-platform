package com.sn.platform.module.assets.mqtt.consumer;// package com.sn.platform.module.assets.mqtt.consumer.message;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.util.json.JsonUtils;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mq.rocketmq.message.EventSecurityMessage;
import com.sn.platform.framework.mqtt.subscribe.MessageListenerRegistry;
import com.sn.platform.module.assets.api.driver.event.AlarmDataEventData;
import com.sn.platform.module.assets.api.driver.event.BizDataChangeDataEvent;
import com.sn.platform.module.assets.api.driver.event.JetlinksMessage;
import com.sn.platform.module.assets.enums.MqttTopicConstant;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import com.sn.platform.module.assets.mq.producer.EventRegisterEventProducer;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.core.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;


/**
 * MQTT信息接收
 */
@Component
@Slf4j
public class EnvMessageSubscribeHandle extends MessageListenerRegistry {

    @Value("${alarm.receive:false}")
    private boolean receive;
    @Resource
    private EventRegisterEventProducer eventRegisterEventProducer;
    @Resource
    @Lazy
    private ApplicationEventPublisher publisher;
    
    @Override
    public void onMessage(String topic, Object message) {
        if (ObjectUtil.isNotEmpty(message) && StrUtil.isNotEmpty(String.valueOf(message))) {
            log.debug("topic：{}，收到数据：{}", topic, JsonUtils.toJsonString(message));
            
            // 处理实时数据
            this.handleRealTimeData(topic, message);
            
            // 处理业务数据
            this.handleBusinessData(topic, message);
            
            // 处理报警数据
            this.handleAlarmData(topic, message);
            
            log.debug("结束");
        }
    }
    
    /**
     * 处理实时数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleRealTimeData(String topic, Object message) {
        if (topic.contains(MqttTopicConstant.TOPIC_PARAM_CHANGE)) {
            // PresentDataEvent presentDataEvent = JSON.parseObject(message.toString(), PresentDataEvent.class);
            JetlinksMessage jetlinksMessage = JSON.parseObject((String) message, JetlinksMessage.class);
            if (ObjectUtil.isNull(jetlinksMessage)) {
                log.warn("设备实时数据上报数据解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(jetlinksMessage));
                return;
            }
            // DeviceDataChangeVO payload = JSON.parseObject(jetlinksMessage, DeviceDataChangeVO.class);
            // if (ObjectUtil.isNull(payload)) {
            //     log.warn("设备实时数据上报原始内容解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(payload));
            //     return;
            // }
            // 通知设备上线
            // publisher.publishEvent(DeviceStateMessageEvent.of(String.valueOf(presentDataEvent.getEventId()),
            //                 MessageTypeEnum.REPORT_MESSAGE, payload));

            // 通知设备上报数据处理
            DeviceDataChangeVO payload = new DeviceDataChangeVO();
            payload.setDeviceCode(jetlinksMessage.getDeviceId());
            payload.setProperties(jetlinksMessage.getProperties().entrySet().stream().map(es -> Map.of(es.getKey(), es.getValue())).toList());
            DeviceMessageEvent deviceMessageEvent = DeviceMessageEvent.of(jetlinksMessage.getTraceparent(),
                    MessageTypeEnum.REPORT_MESSAGE,
                    payload,
                    null);
            publisher.publishEvent(deviceMessageEvent);
        }
    }

    /**
     * 处理业务数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleBusinessData(String topic, Object message) {
        if (StringUtils.isNotBlank(message.toString()) && topic.contains(MqttTopicConstant.TOPIC_BIZ_DATA) && receive) {
            BizDataChangeDataEvent data = JSONUtil.toBean(message.toString(), BizDataChangeDataEvent.class);
            // 推送
            EventSecurityMessage eventMessage = EventSecurityMessage.builder()
                    .messageId(String.valueOf(data.getEventId()))
                    .messageType(MessageTypeEnum.BIZ_MESSAGE)
                    .payload(JSONUtil.toJsonStr(data))
                    .typeCode(data.getTypeCode())
                    .type(data.getType())
                    .build();
            eventRegisterEventProducer.send(eventMessage);
        }
    }

    /**
     * 处理报警数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleAlarmData(String topic, Object message) {
        if (topic.contains(MqttTopicConstant.TOPIC_ALARM_DATA) && receive) {
            AlarmDataEventData data = JSONUtil.toBean(message.toString(), AlarmDataEventData.class);
            // 事件推送
            EventSecurityMessage eventMessage = EventSecurityMessage.builder()
                    .messageId(String.valueOf(data.getEventId()))
                    .messageType(MessageTypeEnum.EVENT_MESSAGE)
                    .payload(JSONUtil.toJsonStr(data))
                    .type(data.getType())
                    .typeCode(data.getTypeCode())
                    .build();
            eventRegisterEventProducer.send(eventMessage);
        }
    }
    
    
}
