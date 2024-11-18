package com.sn.platform.module.maintenance.enums;

/**
 * 维修工单状态枚举类，支持状态机实现，默认跳转到下一级状态
 */
public enum RepairOrderStateEnum {

    PENDING_ASSIGNMENT("0", "待派单") {
        @Override
        public RepairOrderStateEnum nextState() {
            return IN_PROGRESS;
        }
    },
    IN_PROGRESS("1", "处理中") {
        @Override
        public RepairOrderStateEnum nextState() {
            return COMPLETED;
        }
    },
    COMPLETED("2", "已完成") {
        @Override
        public RepairOrderStateEnum nextState() {
            throw new UnsupportedOperationException("已完成状态无法跳转到下一级");
        }
    };

    private final String code;
    private final String description;

    RepairOrderStateEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 获取下一个状态
     *
     * @return 下一个状态
     */
    public abstract RepairOrderStateEnum nextState();

    /**
     * 获取状态码
     *
     * @return 状态码
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取状态描述
     *
     * @return 状态描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 根据状态码查找对应的状态
     *
     * @param code 状态码
     * @return 对应的状态，未找到则返回 null
     */
    public static RepairOrderStateEnum fromCode(String code) {
        for (RepairOrderStateEnum state : values()) {
            if (state.code.equals(code)) {
                return state;
            }
        }
        return null;
    }
}