package com.sn.platform.module.linkage.enums.scene;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;

@Getter
@AllArgsConstructor
public enum PeriodUnitEnum {
    seconds(ChronoUnit.SECONDS),
    minutes(ChronoUnit.MINUTES),
    hours(ChronoUnit.HOURS);
    private final TemporalUnit temporal;

}