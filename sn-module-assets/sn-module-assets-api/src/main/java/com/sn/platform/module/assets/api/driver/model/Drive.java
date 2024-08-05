package com.sn.platform.module.assets.api.driver.model;

import lombok.Data;

import java.util.Date;

@Data
public class Drive {
    private String id;
    private String driveIdentify;
    private String driveName;
    private String topic;
    private String cmdTopic;
    private boolean status;
    private boolean active;
    private Date timestamp;
}