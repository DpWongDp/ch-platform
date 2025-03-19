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
     * 待派单
     */
    waitDispatch,

    /**
     * 未开始
     */
    waitStart,

    /**
     * 待处理
     */
    waitProcess,

    /**
     * 处理中
     */
    handing,

    /**
     * 已暂停
     */
    paused,

    /**
     * 正常完成
     */
    done,

    /**
     * 超时完成
     */
    timeOutDone,

    /**
     * 超时未完成
     */
    timeOutUnDone,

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
