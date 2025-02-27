package com.sn.platform.module.building.enums.depreciationscheme;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 资产折旧方案首次折旧时间类型枚举类
 * @date 2025/2/27
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PACKAGE)
public enum DepreciationSchemeTypeEnums {

    CURRENT_MONTH(0,"采购登记当月"),
    NEXT_MONTH(1,"采购登记次月"),
    ;

    private final Integer code;

    private final String name;
}
