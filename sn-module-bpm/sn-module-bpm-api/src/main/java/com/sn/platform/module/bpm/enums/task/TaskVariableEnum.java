package com.sn.platform.module.bpm.enums.task;

import lombok.Getter;

/**
 * <h1>任务变量枚举类</h1>
 * 通用字段可以放置此处
 * @author laona
 * @since 2023/11/1
 */
@Getter
public enum TaskVariableEnum {

    /**
     * 负责人/审批人参数字段
     * 动态用户的 assigns 为下一个节点的审批人
     */
    ASSIGNS("assigns"),
    /**
     * 审批通过/不通过结果参数字段
     */
    RESULT("result"),
    /**
     * 是否自动派单参数字段
     */
    AUTO("auto");

    private final String key;

    TaskVariableEnum(String key) {
        this.key = key;
    }
}
