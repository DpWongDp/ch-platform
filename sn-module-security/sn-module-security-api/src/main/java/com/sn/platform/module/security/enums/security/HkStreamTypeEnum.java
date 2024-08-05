package com.sn.platform.module.security.enums.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author ZHH
 * @description  protocol type
 * @date 2023/11/6 11:01
 */
@AllArgsConstructor
@Getter
public enum HkStreamTypeEnum {

    /**
     * 	码流类型，0:主码流
     * 1:子码流
     * 2:第三码流
     * 参数不填，默认为主码流
     */

    MAIN(0),

    SUB(1),

    THIRD(2)

    ;

    private final Integer code;


}
