package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  海康参数请求
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum HkCommonMapEnum {


    CAMERA_INDEX_CODE("cameraIndexCode"),

    PROTOCOL("protocol"),

    STREAM_TYPE("streamType"),

    RECORD_LOCATION("recordLocation"),

    END_TIME("endTime"),

    BEGIN_TIME("beginTime"),


    ;

    private final String code;


}
