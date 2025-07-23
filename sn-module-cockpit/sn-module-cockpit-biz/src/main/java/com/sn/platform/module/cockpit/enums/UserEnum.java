package com.sn.platform.module.cockpit.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserEnum {

    FJ_ADMIN("房建管理员", "1862435259423354882"),

    YW_USER("运维管理员", "1895307303675379714");

    private final String userName;

    private final String userId;

}