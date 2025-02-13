package com.sn.platform.module.rule.events.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * @author laona
 * @since 2025/2/13
 */
@Getter
public class SchedulingDeleteEvent extends ApplicationEvent {

    public SchedulingDeleteEvent(String taskId, Long tenantId) {
        super(new Object());
        this.taskId = taskId;
        this.tenantId = tenantId;
    }

    public SchedulingDeleteEvent(Object source, String taskId, Long tenantId) {
        super(source);
        this.taskId = taskId;
        this.tenantId = tenantId;
    }

    private final String taskId;
    private final Long tenantId;

    public static SchedulingDeleteEvent of(String taskId, Long tenantId) {
        return new SchedulingDeleteEvent(taskId, tenantId);
    }

}
