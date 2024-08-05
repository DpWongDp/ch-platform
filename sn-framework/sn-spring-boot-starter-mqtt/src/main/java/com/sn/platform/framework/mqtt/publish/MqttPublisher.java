package com.sn.platform.framework.mqtt.publish;

import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.handler.annotation.Header;

/**
 * {@link MqttPublisher},
 *
 * @author ：liDongMing
 */
public interface MqttPublisher {

    void send(String payload);

    /**
     * 往 {@link String},topic 发送命令{@link String},paylaod
     * @param topic 主题
     * @param payload 内容
     */
    void send(@Header(MqttHeaders.TOPIC) String topic, String payload);

    void send(@Header(MqttHeaders.TOPIC) String topic, String payload, @Header(MqttHeaders.QOS) int qos);
}
