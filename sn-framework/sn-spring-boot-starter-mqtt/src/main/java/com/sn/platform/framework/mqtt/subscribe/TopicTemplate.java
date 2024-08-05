package com.sn.platform.framework.mqtt.subscribe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.stereotype.Component;

/**
 * {@link TopicTemplate},
 *
 * @author ：liDongMing
 */
@Component
public class TopicTemplate {

    @Autowired
    MqttPahoMessageDrivenChannelAdapter adapter;

    public void add(String topic){
        adapter.addTopic(topic);
    }

    public void add(String... topic){
        adapter.addTopic(topic);
    }

    public void add(String topic, int qos){
        adapter.addTopic(topic,qos);
    }

    public void remove(String topic){
        adapter.removeTopic(topic);
    }

    public void remove(String... topic){
        adapter.removeTopic(topic);
    }

    public String[] getTopics(){
        return adapter.getTopic();
    }
}
