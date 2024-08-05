package com.sn.platform.module.knowl.enums.examineinfo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 培训状态枚举类
 * @author LLD
 * @date 2023/10/27
 */
@Getter
@AllArgsConstructor
public enum TrainStateEnum {

    /**
     * 未开始
     */
    NOT_START(0),
    /**
     * 进行中
     */
    START(1),
    /**
     * 已结束
     */
    END(2);

    private final Integer value;
}
