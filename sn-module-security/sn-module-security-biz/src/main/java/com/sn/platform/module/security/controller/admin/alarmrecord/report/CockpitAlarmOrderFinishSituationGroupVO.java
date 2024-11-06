package com.sn.platform.module.security.controller.admin.alarmrecord.report;

import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.framework.common.core.KeyValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <h1></h1>
 * @author laona
 * @since 2024-11-06
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CockpitAlarmOrderFinishSituationGroupVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6159914473699875549L;
    
    @Schema(description = "工单数(件)")
    private BigDecimal totalOrder;
    
    @Schema(description = "平均耗时(h)")
    private BigDecimal avgCostTime;
    
    @Schema(description = "平均耗时(h)")
    private List<KeyValue<String, BigDecimal>> datas;
    
    public static CockpitAlarmOrderFinishSituationGroupVO of() {
        return new CockpitAlarmOrderFinishSituationGroupVO();
    }
    
    public static CockpitAlarmOrderFinishSituationGroupVO ofWithDefaultValue() {
        CockpitAlarmOrderFinishSituationGroupVO resultVO = CockpitAlarmOrderFinishSituationGroupVO.of();
        resultVO.setTotalOrder(BigDecimal.ZERO);
        resultVO.setAvgCostTime(BigDecimal.ZERO);
        resultVO.setDatas(CollectionUtil.newArrayList());
        return resultVO;
    }
}
