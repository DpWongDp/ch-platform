package com.sn.platform.framework.event.core.enums;

import lombok.Getter;


@Getter
public enum ServerTypeEnum {

    SECURITY(1, "安全管理");


    private final Integer code;
    private final String description;

    ServerTypeEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
