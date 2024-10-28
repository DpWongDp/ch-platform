package com.sn.platform.module.system.enums.permission;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 角色类型枚举类
 * @date 2024/10/25
 */
@Getter
@AllArgsConstructor
public enum RoleInfoEnum {

    /**
     * 流程默认发起人角色
     */
    PROCESS_INITIATOR("流程默认发起人角色","process_initiator")
    ;
    private String name;

    private String code;

}
