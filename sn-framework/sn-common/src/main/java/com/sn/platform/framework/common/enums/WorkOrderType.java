package com.sn.platform.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum WorkOrderType {

    MAINTENANCE("维保工单"),
    REPAIR("维修工单"),
    INSPECTION("巡检工单"),
    ALARM("告警工单");

    private final String orderName;

    public static WorkOrderType fromOrderName(String orderName) {
        for (WorkOrderType type : values()) {
            if (type.getOrderName().equals(orderName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("未知的工单类型: " + orderName);
    }
}