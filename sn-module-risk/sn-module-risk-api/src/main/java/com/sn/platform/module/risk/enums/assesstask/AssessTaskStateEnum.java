package com.sn.platform.module.risk.enums.assesstask;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <h1>评估流程状态枚举类</h1>
 * @author LLD
 * @date 2023/11/6
 */
@Getter
@AllArgsConstructor
public enum AssessTaskStateEnum {

    /**
     * 评估流程状态
     */
    WAITING_START(0, "待派发"){
        @Override
        public AssessTaskStateEnum getApproveType() {
            return LEADER_COLLECT;
        }

        @Override
        public AssessTaskStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    LEADER_COLLECT(1, "业务领导汇总") {
        @Override
        public AssessTaskStateEnum getApproveType() {
            return CHECKED;
        }

        @Override
        public AssessTaskStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    CHECKED(2, "已审核") {
        @Override
        public AssessTaskStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public AssessTaskStateEnum getRejectType() {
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

    private static final Map<Integer, AssessTaskStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(AssessTaskStateEnum.values())
                .collect(Collectors.toMap(AssessTaskStateEnum::getCode, Function.identity()));
    }

    public static AssessTaskStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public AssessTaskStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public AssessTaskStateEnum getRejectType();
}
