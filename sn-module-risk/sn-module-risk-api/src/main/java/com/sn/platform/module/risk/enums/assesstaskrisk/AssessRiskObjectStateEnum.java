package com.sn.platform.module.risk.enums.assesstaskrisk;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 安全风险任务流程状态
 * @author LLD
 * @date 2023/11/6
 */
@Getter
@AllArgsConstructor
public enum AssessRiskObjectStateEnum {

    /**
     * 安全风险任务流程状态
     */
    WAITING_START(0, "待派发"){
        @Override
        public AssessRiskObjectStateEnum getApproveType() {
            return SALESMAN_AUDIT;
        }

        @Override
        public AssessRiskObjectStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    SALESMAN_AUDIT(1, "业务员评估"){
        @Override
        public AssessRiskObjectStateEnum getApproveType() {
            return LEADER_AUDIT;
        }

        @Override
        public AssessRiskObjectStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    LEADER_AUDIT(2, "业务领导审核") {
        @Override
        public AssessRiskObjectStateEnum getApproveType() {
            return CHECKED;
        }

        @Override
        public AssessRiskObjectStateEnum getRejectType() {
            return SALESMAN_AUDIT;
        }
    },
    CHECKED(3, "已审核") {
        @Override
        public AssessRiskObjectStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public AssessRiskObjectStateEnum getRejectType() {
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

    private static final Map<Integer, AssessRiskObjectStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(AssessRiskObjectStateEnum.values())
                .collect(Collectors.toMap(AssessRiskObjectStateEnum::getCode, Function.identity()));
    }

    public static AssessRiskObjectStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public AssessRiskObjectStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public AssessRiskObjectStateEnum getRejectType();
}
