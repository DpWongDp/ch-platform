package com.sn.platform.module.linkage.enums.scene;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author laona
 * @since 2025/1/15
 */
@Getter
@AllArgsConstructor
public enum SceneSelectorTypeEnum {
    /**
     * 所有设备
     */
    all,
    /**
     * 特定设备
     */
    fixed;

    public String getText() {
        return this.name();
    }
}
