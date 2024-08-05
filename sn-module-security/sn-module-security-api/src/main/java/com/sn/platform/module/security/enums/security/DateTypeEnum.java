package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description 时间类型
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DateTypeEnum {

    /**
     * 事件完成状态
     */
    YEAR("year",1,2),
    MONTH("month",0,1),
    WEEK("week",0,0),

    DAY("day",0,0);

    private final String value;

    private final Integer type;

    private final Integer trendType;

}
