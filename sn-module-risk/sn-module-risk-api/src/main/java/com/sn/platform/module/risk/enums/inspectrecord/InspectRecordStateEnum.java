package com.sn.platform.module.risk.enums.inspectrecord;

import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <h1>检查任务记录状态枚举类</h1>
 * @author laona
 * @since 2023/11/8
 */
@Getter
@AllArgsConstructor
public enum InspectRecordStateEnum {

    JUDGING(0, "审核中") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            return REFORM_WAIT;
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            return NO_VULNERABILITY;
        }
    },
    NO_VULNERABILITY(1, "无隐患") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }
    },
    REFORM_WAIT(2, "待整改") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            return ACCEPT_WAIT;
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }
    },
    ACCEPT_WAIT(3, "待验收") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            return SUCCESS_ACCEPTED;
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            return REVIEW_REFORM_WAIT;
        }
    },
    SUCCESS_ACCEPTED(4, "已整改") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }
    },
    REVIEW_REFORM_WAIT(5, "再次待整改") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            return REVIEW_ACCEPT_WAIT;
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }
    },
    REVIEW_ACCEPT_WAIT(6, "复查后待验收") {
        @Override
        public InspectRecordStateEnum getApproveType() {
            return SUCCESS_ACCEPTED;
        }

        @Override
        public InspectRecordStateEnum getRejectType() {
            return REVIEW_REFORM_WAIT;
        }
    }
    ;


    /**
     * 编码
     */
    private final Integer code;
    /**
     * 类型信息
     */
    private final String type;

    private static final Map<Integer, InspectRecordStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(InspectRecordStateEnum.values())
                           .collect(Collectors.toMap(InspectRecordStateEnum::getCode, Function.identity()));
    }

    public static InspectRecordStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public InspectRecordStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public InspectRecordStateEnum getRejectType();
}
