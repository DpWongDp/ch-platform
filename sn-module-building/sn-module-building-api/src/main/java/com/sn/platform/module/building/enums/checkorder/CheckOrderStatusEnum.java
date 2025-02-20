package com.sn.platform.module.building.enums.checkorder;

import com.sn.platform.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>盘点订单状态枚举类</h1>
 *
 * @author laona
 * @since 2025/2/20
 */
@Getter
@AllArgsConstructor
public enum CheckOrderStatusEnum implements IntArrayValuable {

    /**
     * 未开始
     */
    waitStart,
    /**
     * 处理中
     */
    handing,
    /**
     * 已完成
     */
    done,
    /**
     * 已过期
     */
    expired,
    /**
     * 已取消
     */
    cancelled;

    public int getOrdinal() {
        return this.ordinal();
    }

    @Override
    public int[] array() {
        return new int[0];
    }
}
