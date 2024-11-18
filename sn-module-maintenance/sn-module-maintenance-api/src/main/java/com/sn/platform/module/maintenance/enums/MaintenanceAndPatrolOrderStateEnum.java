package com.sn.platform.module.maintenance.enums;

/**
 * 保养和巡检工单状态枚举类，支持状态机实现，默认跳转到下一级状态
 */
public enum MaintenanceAndPatrolOrderStateEnum {

    PENDING_ASSIGNMENT("0", "待派单") {
        @Override
        public MaintenanceAndPatrolOrderStateEnum nextState() {
            return IN_PROGRESS;
        }
    },
    IN_PROGRESS("1", "处理中") {
        @Override
        public MaintenanceAndPatrolOrderStateEnum nextState() {
            return UNDER_REVIEW;
        }
    },
    UNDER_REVIEW("2", "审核中") {
        @Override
        public MaintenanceAndPatrolOrderStateEnum nextState() {
            return COMPLETED;
        }
    },
    COMPLETED("3", "已完成") {
        @Override
        public MaintenanceAndPatrolOrderStateEnum nextState() {
            throw new UnsupportedOperationException("已完成状态无法跳转到下一级");
        }
    };

    private final String code;
    private final String description;

    MaintenanceAndPatrolOrderStateEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 获取下一个状态
     *
     * @return 下一个状态
     */
    public abstract MaintenanceAndPatrolOrderStateEnum nextState();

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
    public static MaintenanceAndPatrolOrderStateEnum fromCode(String code) {
        for (MaintenanceAndPatrolOrderStateEnum state : values()) {
            if (state.code.equals(code)) {
                return state;
            }
        }
        return null;
    }
}