package com.sn.platform.module.cockpit.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserEnum {

    FJ_ADMIN("房建管理员", "1862435259423354882");

    private final String userName;

    private final String userId;

}