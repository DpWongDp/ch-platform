package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static cn.hutool.core.util.ArrayUtil.firstMatch;

/**
 * Bim告警状态推送
 *
 * @author ""
 */
@AllArgsConstructor
@Getter
public enum BimDealResultEnum {
    UNPROCESSED(1, "未处理"),

    CLOSE(2, "关闭"),

    Processed(11, "已处理");

    /**
     * 场景
     */
    private final Integer value;
    /**
     * 场景名
     */
    private final String explain;


    public static BimDealResultEnum valueOf(Integer value) {
        return firstMatch(sceneEnum -> sceneEnum.getValue().equals(value), values());
    }

}
