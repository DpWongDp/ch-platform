package com.sn.platform.module.security.enums.appointment;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 预约流程状态
 * @author LLD
 */
@Getter
@AllArgsConstructor
public enum VisitorAppointmentStateEnum {

    /**
     * 预约流程状态
     */

    NOT_VISITED(-2, "未到访"){
        @Override
        public VisitorAppointmentStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public VisitorAppointmentStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    RETURNED(-1, "已驳回"){
        @Override
        public VisitorAppointmentStateEnum getApproveType() {
            return WAITING_AUDIT;
        }

        @Override
        public VisitorAppointmentStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    WAITING_START(0, "待提交"){
        @Override
        public VisitorAppointmentStateEnum getApproveType() {
            return WAITING_AUDIT;
        }

        @Override
        public VisitorAppointmentStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    WAITING_AUDIT(1, "待审核") {
        @Override
        public VisitorAppointmentStateEnum getApproveType() {
            return APPOINTMENT;
        }

        @Override
        public VisitorAppointmentStateEnum getRejectType() {
            return RETURNED;
        }
    },
    APPOINTMENT(2, "已预约") {
        @Override
        public VisitorAppointmentStateEnum getApproveType() {
            return SUCCEED;
        }

        @Override
        public VisitorAppointmentStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    SUCCEED(3, "已到访") {
        @Override
        public VisitorAppointmentStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public VisitorAppointmentStateEnum getRejectType() {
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

    private static final Map<Integer, VisitorAppointmentStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(VisitorAppointmentStateEnum.values())
                .collect(Collectors.toMap(VisitorAppointmentStateEnum::getCode, Function.identity()));
    }

    public static VisitorAppointmentStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public VisitorAppointmentStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public VisitorAppointmentStateEnum getRejectType();
}
