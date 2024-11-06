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
 * 安防驾驶舱-安防工单统计VO
 *
 * @author laona
 * @since 2024-11-06
 */
@Data
@Schema(description = "管理后台 - 安防驾驶舱-安防工单统计VO")
@AllArgsConstructor
@NoArgsConstructor
public class CockpitAlarmOrderParkVO implements Serializable {
    
    @Schema(description = "处理中工单总数")
    private BigDecimal totalHandling;
    
    @Schema(description = "已处理工单数据")
    private List<KeyValue<String, BigDecimal>> handledList;
    
    @Schema(description = "处理中工单数据")
    private List<KeyValue<String, BigDecimal>> handlingList;
    
    public static CockpitAlarmOrderParkVO ofWithDefaultValue() {
        CockpitAlarmOrderParkVO result = CockpitAlarmOrderParkVO.of();
        result.setTotalHandling(BigDecimal.ZERO);
        result.setHandledList(Lists.newArrayList());
        result.setHandlingList(Lists.newArrayList());
        return result;
    }
    
    private static CockpitAlarmOrderParkVO of() {
        return new CockpitAlarmOrderParkVO();
    }
}
