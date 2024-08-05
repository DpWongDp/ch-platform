package com.sn.platform.framework.mqtt.factory;

import com.sn.platform.framework.mqtt.api.MqttMessage;

/**
 * {@link DefaultMqttMessage},
 *
 * @author ：liDongMing
 */
public class DefaultMqttMessage implements MqttMessage {

    @Override
    public void onMessage(String topic, Object message) {
        String s = message.toString();
        System.out.println(topic.concat(",").concat(s).concat("--- DefaultMqttMessage"));
    }
}
