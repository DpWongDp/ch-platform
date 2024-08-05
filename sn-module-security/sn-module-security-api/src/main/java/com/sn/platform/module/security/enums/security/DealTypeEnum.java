package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  处理方式（0人工处理 1仅做记录）
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum DealTypeEnum {


    ARTIFICIAL("人工处理",0),

    RECORD("仅做记录",1);

    private final String describe;

    private final Integer value;

}
