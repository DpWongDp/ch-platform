package com.sn.platform.module.knowl.enums.traininfo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 是否考核枚举类
 * @author LLD
 * @date 2023/10/30
 */
@Getter
@AllArgsConstructor
public enum ExamineEnum {

    /**
     * 否
     */
    NO(0),
    /**
     * 是
     */
    YES(1);

    private final Integer value;
}
