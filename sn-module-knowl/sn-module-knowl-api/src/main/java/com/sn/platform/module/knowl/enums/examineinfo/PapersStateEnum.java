package com.sn.platform.module.knowl.enums.examineinfo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 试卷状态枚举类
 * @author LLD
 * @date 2023/10/27
 */
@Getter
@AllArgsConstructor
public enum PapersStateEnum {

    /**
     * 待考
     */
    WAIT_START(-1),
    /**
     * 缺考
     */
    NOT_PAPERS(0),
    /**
     * 参考
     */
    OVER_PAPERS(1);

    private final Integer value;
}
