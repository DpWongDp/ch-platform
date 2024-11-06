package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>安防事件-告警记录VO</h1>
 *
 * @author laona
 * @since 2024-11-06
 */
@Data
@Schema(description = "管理后台 - 安防事件-告警记录VO")
public class CockpitRecordTodayVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 6550673486186764933L;
    
    @Schema(description = "未确认总数")
    private BigDecimal totalUnconfirmed;
    
    @Schema(description = "今日已确认")
    private BigDecimal todayConfirmed;
    
    @Schema(description = "今日未确认")
    private BigDecimal todayUnconfirmed;
    
    @Schema(description = "今日事件总数")
    private BigDecimal todayTotal;
    
    public static CockpitRecordTodayVO of() {
        return new CockpitRecordTodayVO();
    }
    
    public static CockpitRecordTodayVO ofWithDefaultValue() {
        CockpitRecordTodayVO resultVO = CockpitRecordTodayVO.of();
        resultVO.setTotalUnconfirmed(BigDecimal.ZERO);
        resultVO.setTodayConfirmed(BigDecimal.ZERO);
        resultVO.setTotalUnconfirmed(BigDecimal.ZERO);
        resultVO.setTodayTotal(BigDecimal.ZERO);
        return resultVO;
    }
}
