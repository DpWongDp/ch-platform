package com.sn.platform.module.security.api.security.dto;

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
 * @author 鱼丝
 * @version 1.0
 * @description: 告警工单完结情况response DTO
 * @date 2025/1/17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlarmOrderFinishSituationRespDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6159914473699875549L;

    @Schema(description = "工单数(件)")
    private BigDecimal totalOrder;

    @Schema(description = "平均耗时(h)")
    private BigDecimal avgCostTime;

    @Schema(description = "平均耗时(h)")
    private List<KeyValue<String, BigDecimal>> datas;

    public static AlarmOrderFinishSituationRespDTO of() {
        return new AlarmOrderFinishSituationRespDTO();
    }

    public static AlarmOrderFinishSituationRespDTO ofWithDefaultValue() {
        AlarmOrderFinishSituationRespDTO resultVO = AlarmOrderFinishSituationRespDTO.of();
        resultVO.setTotalOrder(BigDecimal.ZERO);
        resultVO.setAvgCostTime(BigDecimal.ZERO);
        resultVO.setDatas(CollectionUtil.newArrayList());
        return resultVO;
    }
}
