package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * 工单状态
 *
 * @author ""
 */
@AllArgsConstructor
@Getter
public enum EventStatusEnum {
    PROCESSING(1, "处理中"),

    PROCESSED(2, "已处理"),

    WAITING(0, "待派单");

    /**
     * 场景
     */
    private final Integer scene;
    /**
     * 场景名
     */
    private final String name;


    public static EventStatusEnum valueOf(Integer scene) {
        return firstMatch(sceneEnum -> sceneEnum.getScene().equals(scene), values());
    }

}
