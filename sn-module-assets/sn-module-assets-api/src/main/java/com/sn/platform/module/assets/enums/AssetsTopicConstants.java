package com.sn.platform.module.assets.enums;

/**
 * <h1>消息队列 topic 枚举类</h1>
 *
 * @author LLD
 * @since 2024/9/9
 */
public interface AssetsTopicConstants {

    /**
     * 发送能源延时消息生产者Topic
     */
    String ENERGY_TIMED_MESSAGE_PRODUCER = "tp_energy_timed_message_report";

    /**
     * 发送人员通行消息生产者Topic
     */
    String PERSONNEL_MESSAGE_PRODUCER = "tp_personnel_message_report";

    /**
     * 发送停车场消息生产者Topic
     */
    String PARKING_MESSAGE_PRODUCER = "tp_parking_message_report";

}
