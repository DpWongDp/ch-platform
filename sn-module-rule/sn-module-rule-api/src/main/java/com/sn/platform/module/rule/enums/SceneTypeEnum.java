package com.sn.platform.module.rule.enums;

import com.sn.platform.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.Serializable;
import java.util.Arrays;

/**
 * <h1>场景类型</h1>
 * @author laona
 * @since 2025/1/16
 */
@Getter
@AllArgsConstructor
public enum SceneTypeEnum implements Serializable, IntArrayValuable {

    device("设备触发"),

    timer("定时触发"),

    manual("手动触发"),
    ;

    /**
     * 触发器类型名称
     */
    private final String text;

    public String getId() {
        return name();
    }

    public static final int[] ARRAYS = Arrays.stream(values())
            .mapToInt(SceneTypeEnum::ordinal)
            .toArray();

    @Override
    public int[] array() {
        return ARRAYS;
    }
}
