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
public enum AlarmOrderStateEnum {

    /**
     * 工单流程状态
     */
    UNCOMMIT(0, "待提交"){
        @Override
        public AlarmOrderStateEnum getApproveType() {
            return HANDLING;
        }

        @Override
        public AlarmOrderStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    HANDLING(1, "处理中") {
        @Override
        public AlarmOrderStateEnum getApproveType() {
            return HANDLED;
        }

        @Override
        public AlarmOrderStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    HANDLED(2, "已处理") {
        @Override
        public AlarmOrderStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public AlarmOrderStateEnum getRejectType() {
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

    private static final Map<Integer, AlarmOrderStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(AlarmOrderStateEnum.values())
                .collect(Collectors.toMap(AlarmOrderStateEnum::getCode, Function.identity()));
    }

    public static AlarmOrderStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public AlarmOrderStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public AlarmOrderStateEnum getRejectType();
}
