package com.sn.platform.module.rule.dal.domain.scene.trigger;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.Assert;

import java.io.Serial;
import java.io.Serializable;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Set;

/**
 * @author laona
 * @since 2025/1/16
 */
public class TimerSpec implements Serializable {
    @Serial
    private static final long serialVersionUID = -850171324681305858L;

    @Schema(description = "触发方式")
    @NotNull
    private Trigger trigger;

    @Schema(description = "使用日程标签进行触发")
    private Set<String> scheduleTags;

    //Cron表达式
    @Schema(description = "触发方式为[cron]时不能为空")
    private String cron;

    @Schema(description = "执行的时间.为空则表示每天,触发方式为[week]则为1-7,触发方式为[month]时则为1-31")
    private Set<Integer> when;

    @Schema(description = "执行模式,一次还是周期执行")
    private ExecuteMod mod;

    @Schema(description = "执行模式为[period]时不能为空")
    private Period period;

    @Schema(description = "执行模式为[once]时不能为空")
    private Once once;

    @Getter
    @Setter
    @AllArgsConstructor(staticName = "of")
    @NoArgsConstructor
    public static class Once implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;
        //时间点
        @Schema(description = "时间点.格式:[hh:mm],或者[hh:mm:ss]")
        @NotBlank
        private String time;

    }

    @Getter
    @Setter
    public static class Period implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;
        //周期执行的时间区间
        @Schema(description = "执行时间范围从.格式:[hh:mm],或者[hh:mm:ss]")
        private String from;
        @Schema(description = "执行时间范围止.格式:[hh:mm],或者[hh:mm:ss]")
        private String to;

        @Schema(description = "周期值，如:每[every][unit]执行一次")
        private int every;

        @Schema(description = "周期执行单位")
        private PeriodUnit unit;

    }

    @AllArgsConstructor
    public enum PeriodUnit {
        seconds(ChronoUnit.SECONDS),
        minutes(ChronoUnit.MINUTES),
        hours(ChronoUnit.HOURS);
        private final TemporalUnit temporal;

    }

    public enum ExecuteMod {
        period,
        once
    }

    public enum Trigger {
        //按周
        week,
        //按月
        month,
        //cron表达式
        cron,
        /**
         * 按日历
         */
        calender
    }

    public void validate() {
        if (trigger == null) {
            Assert.hasText(cron, "error.scene_rule_timer_cron_cannot_be_empty");
        }
        // FIXME: 补充逻辑
        // if (trigger == Trigger.cron) {
        //     try {
        //         toCronExpression();
        //     } catch (Throwable e) {
        //         ValidationException exception = new ValidationException("cron", "error.cron_format_error", cron);
        //         exception.addSuppressed(e);
        //         throw exception;
        //     }
        // } else {
        //     nextDurationBuilder().apply(ZonedDateTime.now());
        // }

    }
}
