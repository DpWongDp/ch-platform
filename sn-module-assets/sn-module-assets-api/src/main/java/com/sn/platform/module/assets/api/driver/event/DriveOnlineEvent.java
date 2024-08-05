package com.sn.platform.module.assets.api.driver.event;

import lombok.Data;

import java.util.Date;

@Data
public class DriveOnlineEvent {
    private String eventId;
    /**
     * 驱动标识符
     */
    private String driveIdentify;
    /**
     * 驱动名称
     */
    private String driveName;
    /**
     * 下发设备的topic
     */
    private String topic;
    /**
     * 设备类型编码
     */
    private String typeCode;
    /**
     * 下发命令的topic
     */
    private String commandTopic;

    private Date timestamp;
}
