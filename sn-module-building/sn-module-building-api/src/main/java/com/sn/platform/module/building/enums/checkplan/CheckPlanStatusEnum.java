package com.sn.platform.module.building.enums.checkplan;

import com.sn.platform.framework.common.core.IntArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @description: 盘点计划状态枚举
 * @author 鱼丝
 * @date 2025/3/11
 * @version 1.0
 */
@Getter
@AllArgsConstructor
public enum CheckPlanStatusEnum implements IntArrayValuable {

    /**
     * 停用
     */
    STOP,

    /**
     * 启用
     */
    ACTIVATE,

    /**
     * 已失效
     */
    LOSE_EFFECTIVENESS
    ;

    @Override
    public int[] array() {
        return new int[0];
    }
}
