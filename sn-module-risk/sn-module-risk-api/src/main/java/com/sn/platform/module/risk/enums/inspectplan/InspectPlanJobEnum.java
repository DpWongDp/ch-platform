package com.sn.platform.module.risk.enums.inspectplan;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>检查计划定时任务枚举类</h1>
 * @author laona
 * @since 2023/11/7
 */
@Getter
@AllArgsConstructor
public enum InspectPlanJobEnum {

    TASK_WAITING(0, "未生成记录"),
    TASK_WAS_GENERATED(1, "已经生成记录"),
    ;


    /**
     * 编码
     */
    private final Integer code;
    /**
     * 文字描述
     */
    private final String message;
}
