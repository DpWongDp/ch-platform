package com.sn.platform.framework.mqtt.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link MqttMessage},
 *
 * @author ：liDongMing
 */
public interface MqttMessage {
    Logger logger = LoggerFactory.getLogger(MqttMessage.class);

    void onMessage(String topic,Object message);

}
