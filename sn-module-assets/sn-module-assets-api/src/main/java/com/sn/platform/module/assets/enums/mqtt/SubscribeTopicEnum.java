package com.sn.platform.module.assets.enums.mqtt;

/**
 * 平台约定消费者订阅的Topic 枚举类
 * @author LLD
 * @date 2024/10/28
 */
public enum SubscribeTopicEnum {


    /**
     * (实时数据)属性数据Topic
     */
    REAL_TIME_PROPERTIES_DATA_TOPIC("/iot/real_time_data/properties"),
    /**
     * (实时数据)事件数据Topic
     */
    REAL_TIME_EVENT_DATA_TOPIC("/iot/real_time_data/event"),
    /**
     * (实时数据)服务数据Topic
     */
    REAL_TIME_FUNCTION_DATA_TOPIC( "/iot/real_time_data/function"),


    /**
     * （业务数据）人员通行Topic
     */
    BUSINESS_PERSONNEL_PASSAGE_DATA_TOPIC("/iot/business_data/personnel_passage"),
    /**
     * （业务数据）车辆通行Topic
     */
    BUSINESS_CAR_PASSAGE_DATA_TOPIC("/iot/business_data/car_passage"),


    /**
     * （告警数据）安全告警Topic
     */
    ALARM_SECURITY_DATA_TOPIC("/iot/alarm_data/security"),
    ;


    /**
     * 订阅的Topic
     */
    private final String subscribeTopic;

    SubscribeTopicEnum( String subscribeTopic) {
        this.subscribeTopic = subscribeTopic;
    }

    public String getSubscribeTopic() {
        return subscribeTopic;
    }
}
