package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>待确认告警数VO</h1>
 * @author laona
 * @since 2024-11-04
 */
@Schema(description = "管理后台 - 待确认告警数 VO")
@Data
public class ReportRecordUnconfirmedRecordVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -4854405333157492824L;
    
    @Schema(description = "今日已确认")
    private BigDecimal confirmedToday;
    
    @Schema(description = "今日新增告警总数")
    private BigDecimal increaseOnToday;
    
    @Schema(description = "非今天的待确认总数")
    private BigDecimal unconfirmedBeforeToday;
    
    
    public static ReportRecordUnconfirmedRecordVO ofWithDefaultValue() {
        ReportRecordUnconfirmedRecordVO result = new ReportRecordUnconfirmedRecordVO();
        result.setConfirmedToday(BigDecimal.ZERO);
        result.setIncreaseOnToday(BigDecimal.ZERO);
        result.setUnconfirmedBeforeToday(BigDecimal.ZERO);
        return result;
    }
}
