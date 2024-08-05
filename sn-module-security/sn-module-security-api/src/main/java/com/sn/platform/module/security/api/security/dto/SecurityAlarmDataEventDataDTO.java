package com.sn.platform.module.security.api.security.dto;

import lombok.Data;

import java.util.List;

/**
 * 报警事件
 * @Author ZHH
 */
@Data
public class SecurityAlarmDataEventDataDTO {

    private String imageUrl;

    private String url;

    private List<SecurityAlarmCrossDataDTO> commonPic;
    //重点、陌生人
    private SecurityAlarmFaceCrossDataDTO faceRecognitionResult;
    //黑名单 超速 违停 逆行
    private SecurityAlarmCrossDataDTO picUrl;

    private String plateNo;

    private String speed;

    private String curTemperature;

    private String fireMaxTemperature;

}
