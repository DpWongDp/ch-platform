package com.sn.platform.module.security.enums.alarmorder;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 工单状态
 * @author LLD
 * @date 2024/10/30
 */
@Getter
@AllArgsConstructor
public enum SecurityAlarmOrderStateEnum {

    /**
     * 工单流程状态
     */
    WAITING_START(0, "待提交"){
        @Override
        public SecurityAlarmOrderStateEnum getApproveType() {
            return WAITING_AUDIT;
        }

        @Override
        public SecurityAlarmOrderStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    WAITING_AUDIT(1, "处理中") {
        @Override
        public SecurityAlarmOrderStateEnum getApproveType() {
            return SUCCEED;
        }

        @Override
        public SecurityAlarmOrderStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    SUCCEED(2, "已处理") {
        @Override
        public SecurityAlarmOrderStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public SecurityAlarmOrderStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    ;

    /**
     * 编码
     */
    private final Integer code;
    /**
     * 类型信息
     */
    private final String type;

    private static final Map<Integer, SecurityAlarmOrderStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(SecurityAlarmOrderStateEnum.values())
                .collect(Collectors.toMap(SecurityAlarmOrderStateEnum::getCode, Function.identity()));
    }

    public static SecurityAlarmOrderStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public SecurityAlarmOrderStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public SecurityAlarmOrderStateEnum getRejectType();
}
