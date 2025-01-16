package com.sn.platform.module.linkage.enums.scene;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;

/**
 * @author laona
 * @since 2025/1/15
 */
@Getter
@AllArgsConstructor
public enum SceneSourceTypeEnum {

    //固定值
    fixed,
    //来自上游
    upper,
    //通过关系选择
    relation;

    public static Optional<SceneSourceTypeEnum> of(String source) {
        for (SceneSourceTypeEnum value : values()) {
            if (value.name().equals(source)) {
                return Optional.of(value);
            }
        }
        return Optional.empty();
    }

    public String getText() {
        return name();
    }
}
