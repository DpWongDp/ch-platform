package com.sn.platform.module.security.api.security.dto;

import lombok.Data;

/**
 * 报警事件
 * @Author ZHH
 */
@Data
public class SecurityAlarmFaceSnapDataDTO {

    private String ageGroup;

    private String gender;

    private String bkgUrl;

    private String faceUrl;

    private String faceTime;

}
