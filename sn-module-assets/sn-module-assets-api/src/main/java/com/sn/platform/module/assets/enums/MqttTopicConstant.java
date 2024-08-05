package com.sn.platform.module.assets.enums;

public interface MqttTopicConstant {
    /**
     * mqtt 业务数据topic
     */
    String TOPIC_BIZ_DATA = "iot_business_data";
    /**
     * mqtt 实时数据topic
     */
    String TOPIC_PARAM_CHANGE = "iot_param_change";
    /**
     * 驱动上线
     */
    String TOPIC_DRIVE_ONLINE = "iot_drive_online";
    /**
     * mqtt 报警数据topic
     */
    String TOPIC_ALARM_DATA = "iot_alarm";
    /**
     * 命令topic的前缀
     */
    String TOPIC_DRIVE_COMMAND_PREFIX = "iot_command_";

    /**
     * iot->foreign模块的实时数据topic
     */
    String TOPIC_FOREIGN_PARAM_CHANGE = "foreign_param_change";
    /**
     * iot->foreign模块的业务数据topic
     */
    String TOPIC_FOREIGN_BIZ_DATA = "foreign_business_data";

    String TOPIC_IOT_DRIVE_HEARTBEAT = "iot_drive_heartbeat";

    /**
     * iot->foreign模块的报警数据topic
     */
    String TOPIC_FOREIGN_ALARM_DATA = "foreign_alarm_data";

    /**
     * 驱动事件处理结果回调数据 topic
     */
    String TOPIC_FOREIGN_RESULT_DATA = "iot_resp";

}
