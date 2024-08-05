package com.sn.platform.module.security.api.security.dto;

import lombok.Data;

/**
 * 报警事件
 * @Author ZHH
 */
@Data
public class SecurityAlarmCrossDataDTO {

    private String imageUrl;

    private String visiblePicUrl;

    private String vehiclePicUrl;

    private String platePicUrl;

    private String curTemperature;

    private String fireMaxTemperature;

}
