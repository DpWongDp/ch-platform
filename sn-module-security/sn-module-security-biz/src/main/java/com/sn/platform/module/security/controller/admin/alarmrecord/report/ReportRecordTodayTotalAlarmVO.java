package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>今日告警记录总数 VO</h1>
 * @author laona
 * @since 2024-11-04
 */
@Schema(description = "管理后台 - 今日告警记录总数 VO")
@Data
public class ReportRecordTodayTotalAlarmVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 8374263768044482491L;
    /**
     * 今天告警总数
     */
    @Schema(description = "今天告警总数")
    private BigDecimal totalToday;
    /**
     * 本月
     */
    @Schema(description = "本月")
    private BigDecimal currMonth;
    /**
     * 本年
     */
    @Schema(description = "本年")
    private BigDecimal currYear;
    /**
     * 环比
     */
    @Schema(description = "环比")
    private BigDecimal ringRateToday;
    
    public static ReportRecordTodayTotalAlarmVO ofWithDefaultValue() {
        ReportRecordTodayTotalAlarmVO result = new ReportRecordTodayTotalAlarmVO();
        result.setCurrMonth();
        result.setTotalToday();
        result.setCurrYear();
        result.setRingRateToday();
        return result;
    }
    
    public void setTotalToday() {
        this.totalToday = BigDecimal.ZERO;
    }
    
    public void setCurrMonth() {
        this.currMonth = BigDecimal.ZERO;
    }
    
    public void setCurrYear() {
        this.currYear = BigDecimal.ZERO;
    }
    
    public void setRingRateToday() {
        this.ringRateToday = BigDecimal.ZERO;
    }
}
