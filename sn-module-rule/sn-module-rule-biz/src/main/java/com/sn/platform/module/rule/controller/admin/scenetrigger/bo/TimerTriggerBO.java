package com.sn.platform.module.rule.controller.admin.scenetrigger.bo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * <h1>定时触发器</h1>
 * @author laona
 * @since 2025/2/11
 */
@Data
public class TimerTriggerBO implements Serializable {
    @Serial
    private static final long serialVersionUID = -3867626895822352299L;
    /**
     * cron 表达式
     */
    private String cronExpression;
    /**
     * 循环执行，只执行一次则为 0, 循环执行为 1
     */
    private Integer loop;
}
