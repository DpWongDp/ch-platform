package com.sn.platform.module.building.enums.accountmaintenance;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>资产维保状态枚举类</h1>
 *
 * @author laona
 * @since 2025/1/8
 */
@Getter
@AllArgsConstructor
public enum AccountMaintenanceStatusEnum {
    /**
     * 0待派单
     */
    waiting,
    /**
     * 1处理中
     */
    handing,
    /**
     * 2已处理
     */
    finished,
    /**
     * 3审批通过
     */
    approved_success,
    /**
     * 4审批驳回
     */
    approved_failed,
    ;

    /**
     * 状态
     *
     * @return (0待派单,1处理中,2已处理,3审批通过,4审批驳回)
     */
    public Integer getCode() {
        return ordinal();
    }
}
