package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import com.alibaba.nacos.shaded.com.google.common.collect.Lists;
import com.sn.platform.framework.common.core.KeyValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 安防驾驶舱-安防事件统计VO
 *
 * @author laona
 * @since 2024-11-06
 */
@Data
@Schema(description = "管理后台 - 安防驾驶舱-安防事件统计VO")
@AllArgsConstructor
@NoArgsConstructor
public class CockpitAlarmRecordParkVO implements Serializable {
    
    @Schema(description = "未确定告警总数")
    private BigDecimal totalUnconfirmed;
    
    @Schema(description = "已确定告警数据")
    private List<KeyValue<String, BigDecimal>> confirmedList;
    
    @Schema(description = "未确定告警数据")
    private List<KeyValue<String, BigDecimal>> unconfirmedList;
    
    public static CockpitAlarmRecordParkVO ofWithDefaultValue() {
        CockpitAlarmRecordParkVO result = CockpitAlarmRecordParkVO.of();
        result.setTotalUnconfirmed(BigDecimal.ZERO);
        result.setConfirmedList(Lists.newArrayList());
        result.setUnconfirmedList(Lists.newArrayList());
        return result;
    }
    
    private static CockpitAlarmRecordParkVO of() {
        return new CockpitAlarmRecordParkVO();
    }
}
