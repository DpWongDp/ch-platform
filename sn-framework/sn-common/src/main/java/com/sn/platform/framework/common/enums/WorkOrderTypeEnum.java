package com.sn.platform.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
public enum WorkOrderTypeEnum {

    MAINTENANCE("维保工单", 1),
    INSPECTION("巡检工单", 2),
    REPAIR("维修工单", 3),
    ALARM("告警工单", 4);

    private final String orderName;
    private final Integer orderType;

    private static final Map<Integer, WorkOrderTypeEnum> BY_ORDER_TYPE_MAP;
    private static final Map<String, WorkOrderTypeEnum> BY_ORDER_NAME_MAP;

    static {
        BY_ORDER_TYPE_MAP = Arrays.stream(values())
                .collect(Collectors.toMap(WorkOrderTypeEnum::getOrderType, Function.identity()));

        BY_ORDER_NAME_MAP = Arrays.stream(values())
                .collect(Collectors.toMap(WorkOrderTypeEnum::getOrderName, Function.identity()));
    }

    public static WorkOrderTypeEnum fromOrderName(String orderName) {
        WorkOrderTypeEnum type = BY_ORDER_NAME_MAP.get(orderName);
        if (type == null) {
            throw new IllegalArgumentException("未知的工单类型: " + orderName);
        }
        return type;
    }

    public static WorkOrderTypeEnum fromOrderType(Integer orderType) {
        WorkOrderTypeEnum type = BY_ORDER_TYPE_MAP.get(orderType);
        if (type == null) {
            throw new IllegalArgumentException("无效的工单类型值: " + orderType);
        }
        return type;
    }
}