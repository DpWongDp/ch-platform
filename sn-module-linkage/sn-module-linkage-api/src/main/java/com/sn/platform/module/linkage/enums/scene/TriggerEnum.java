package com.sn.platform.module.linkage.enums.scene;

public enum TriggerEnum {
        // 按周
        week,
        // 按月
        month,
        // cron表达式
        cron,
        /**
         * 按日历
         *
         * @see CalendarHolder
         * @see TimerSpec#wrapIntervalFlux(Flux)
         */
        calender
    }
