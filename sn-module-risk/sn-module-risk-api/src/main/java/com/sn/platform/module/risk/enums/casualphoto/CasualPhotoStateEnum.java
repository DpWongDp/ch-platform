package com.sn.platform.module.risk.enums.casualphoto;

import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <h1>随手拍事件类型枚举类</h1>
 * @author laona
 * @since 2023/10/30
 */
@Getter
@AllArgsConstructor
public enum CasualPhotoStateEnum {

    JUDGING(0, "审核中") {
        @Override
        public CasualPhotoStateEnum getApproveType() {
            return REFORM_WAIT;
        }

        @Override
        public CasualPhotoStateEnum getRejectType() {
            return NO_VULNERABILITY;
        }
    },
    NO_VULNERABILITY(1, "无隐患") {
        @Override
        public CasualPhotoStateEnum getApproveType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }

        @Override
        public CasualPhotoStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }
    },
    REFORM_WAIT(2, "待整改") {
        @Override
        public CasualPhotoStateEnum getApproveType() {
            return ACCEPT_WAIT;
        }

        @Override
        public CasualPhotoStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }
    },
    ACCEPT_WAIT(3, "待验收") {
        @Override
        public CasualPhotoStateEnum getApproveType() {
            return SUCCESS_ACCEPTED;
        }

        @Override
        public CasualPhotoStateEnum getRejectType() {
            return REFORM_WAIT;
        }
    },
    SUCCESS_ACCEPTED(4, "已整改") {
        @Override
        public CasualPhotoStateEnum getApproveType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
        }

        @Override
        public CasualPhotoStateEnum getRejectType() {
            throw ServiceExceptionUtil.exception("当前状态不允许进行此操做");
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

    private static final Map<Integer, CasualPhotoStateEnum> CODE_CACHE;

    static {
        CODE_CACHE = Arrays.stream(CasualPhotoStateEnum.values())
                      .collect(Collectors.toMap(CasualPhotoStateEnum::getCode, Function.identity()));
    }

    public static CasualPhotoStateEnum valueOf(Integer code) {
        return Optional.ofNullable(CODE_CACHE.get(code))
                .orElseThrow(() -> new UnsupportedOperationException("当前状态不允许进行此操作"));
    }

    /**
     * 批准后的类型
     */
    abstract public CasualPhotoStateEnum getApproveType();

    /**
     * 拒绝后的类型
     */
    abstract public CasualPhotoStateEnum getRejectType();
}
