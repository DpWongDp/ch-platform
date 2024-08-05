package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * 事件类型与流程区分枚举
 *
 * @author ""
 */
@AllArgsConstructor
@Getter
public enum SafeCtrlTypeEnum {

    ACCESSSECURITYMANAGEMENT(1, "出入安全管理"),

    PERSONNELSAFETYMANAGEMENT(2, "人员安全管理"),

    JOBSAFETYMANAGEMENT(3, "作业安全管理"),

    TRANSPORTATIONSAFETYMANAGEMENT(4, "运输安全管理"),

    SAFETYEQUIPMENTMANAGEMENT(5, "重点设备房安全管理");

    /**
     * 场景
     */
    private final Integer scene;
    /**
     * 场景名
     */
    private final String name;


    public static SafeCtrlTypeEnum valueOf(Integer scene) {
        return firstMatch(sceneEnum -> sceneEnum.getScene().equals(scene), values());
    }

}
