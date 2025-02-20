package com.sn.platform.module.building.enums.storebill;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 出库类型枚举类
 * @date 2025/2/20
 */
@Getter
@AllArgsConstructor
public enum DeliveryTypeEnums {


    COLLECTION_OUTBOUND(0,"领用出库"),
    LEND_OUTBOUND(1,"借调出库")
    ;

    private final Integer code;

    private final String name;

}
