package com.sn.platform.module.risk.enums.report;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 安全风险报告流程状态
 * @author LLD
 * @date 2023/11/7
 */
@Getter
@AllArgsConstructor
public enum ReportStateEnum {

    /**
     * 安全风险报告流程状态
     */
    NOT_COMMIT(0, "待提交"){
        @Override
        public ReportStateEnum getApproveType() {
            return SECURITY_LEADER;
        }

        @Override
        public ReportStateEnum getRejectType() {
            throw new UnsupportedOperationException("非法操作");
        }
    },
    SECURITY_LEADER(1, "安全部领导审核"){
        @Override
        public ReportStateEnum getApproveType() {
            return UNIT_LEADER;
        }

        @Override
        public ReportStateEnum getRejectType() {
            return NOT_COMMIT;
        }
    },
    UNIT_LEADER(2, "公司领导审核"){
        @Override
        public ReportStateEnum getApproveType() {
            return CHECKED;
        }

        @Override
        public ReportStateEnum getRejectType() {
            return SECURITY_LEADER;
        }
    },
    CHECKED(3, "已审核") {
        @Override
        public ReportStateEnum getApproveType() {
            throw new UnsupportedOperationException("非法操作");
        }

        @Override
        public ReportStateEnum getRejectType() {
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
    private static final Map<Integer, ReportStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(ReportStateEnum.values())
                .collect(Collectors.toMap(ReportStateEnum::getCode, Function.identity()));
    }

    public static ReportStateEnum valueOf(Integer code) {
        return CODE_CACHE.get(code);
    }

    /**
     * 批准后的类型
     */
    abstract public ReportStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public ReportStateEnum getRejectType();
}
