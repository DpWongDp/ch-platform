package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  产品管理code
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum CommonMapEnum {


    DATA("data","data"),
    ATTR("attr","attr"),
    VALUE("value","value"),
    ONLINE("online", "online"),

    URL("url", "URL"),

    ID("id", "ID"),

    CODE("code", "code"),

    SUCCESS("success", "success"),
    
    TIMESTAMP("timestamp", "timestamp"),

    RTSP_ID("RTSPID", "RTSPID"),
    RTSP("RTSP", "RTSP"),
    ;

    private final String code;

    private final String tmpCode;

}
