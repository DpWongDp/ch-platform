package com.sn.platform.module.building.enums.checkorderdevice;

import com.sn.platform.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 资产盘点状态枚举类
 * @date 2025/3/11
 */
@Getter
@AllArgsConstructor
public enum CheckOrderDeviceStatusEnum implements IntArrayValuable {

    /**
     * 待盘点
     */
    TO_BE_CHECKED,

    /**
     * 正常
     */
    NORMAL,

    /**
     * 盘盈
     */
    INVENTORY_PROFIT,

    /**
     * 盘亏
     */
    INVENTORY_LOSS
    ;

    public int getOrdinal() {
        return this.ordinal();
    }

    @Override
    public int[] array() {
        return new int[0];
    }
}
