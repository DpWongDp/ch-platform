package com.sn.platform.module.linkage.enums.scene;

import com.sn.platform.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * <h1>触发器场景类型枚举类</h1>
 * @author laona
 * @since 2025/1/14
 */
@Getter
@AllArgsConstructor
public enum SceneTriggerTypeEnum implements IntArrayValuable {

    manual("手动触发"),
    collector("采集器触发"),
    timer("定时触发"),
    device("设备触发")
    ;

    /**
     * 触发器类型名称
     */
    private final String text;

    public static final int[] ARRAYS = Arrays.stream(values())
            .mapToInt(SceneTriggerTypeEnum::ordinal)
            .toArray();

    @Override
    public int[] array() {
        return ARRAYS;
    }
}
