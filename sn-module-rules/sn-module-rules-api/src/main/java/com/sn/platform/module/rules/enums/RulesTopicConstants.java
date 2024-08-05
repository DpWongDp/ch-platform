package com.sn.platform.module.rules.enums;

/**
 * <h1>消息队列 topic 枚举类</h1>
 *
 * @author laona
 * @since 2023/11/24
 */
public interface RulesTopicConstants {
    /**
     * 发送事件消息 topic
     */
    String RULES_EVENT_PRODUCER = "rulesEventProducer-out-2";
    /**
     * 发送告警消息 topic
     */
    String RULES_ALARM_PRODUCER = "rulesAlarmProducer-out-1";
    /**
     * 接收事件消息 topic
     */
    String RULES_EVENT_CONSUMER = "rulesEventConsumer-in-2";
    /**
     * 接收告警消息 topic
     */
    String RULES_ALARM_CONSUMER = "rulesAlarmConsumer-in-1";
    
    /**
     * 发送规则处理 topic
     */
    String RULES_RULE_PRODUCER = "rulesMessageProducer-out-0";
    
    /**
     * 接收规则处理 topic
     */
    String RULES_RULE_CONSUMER = "ruleMessageConsumer-in-3";
    
    /**
     * 规则转发生产者 topic
     */
    String RULES_CONSUMER_TOPIC = "rulesSend-out-0";
    
    /**
     * 规则转发消费者 topic
     */
    String RULES_PRODUCER_TOPIC = "rulesSendConsumer-in-0";
}
