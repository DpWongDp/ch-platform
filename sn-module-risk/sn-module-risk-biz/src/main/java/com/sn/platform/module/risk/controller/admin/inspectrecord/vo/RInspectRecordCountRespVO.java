package com.sn.platform.module.risk.controller.admin.inspectrecord.vo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author laona
 * @since 2023/12/8
 */
@Data
public class RInspectRecordCountRespVO implements Serializable {
    private static final long serialVersionUID = 1895326503814053378L;
    /**
     * 总数
     */
    private Long total;
    /**
     * 周环比
     */
    private BigDecimal weekRingRate;
    /**
     * 日环比
     */
    private BigDecimal dayRingRate;
    /**
     * 已检查数量
     */
    private Long inspectCount;
    /**
     * 完成率
     */
    private BigDecimal finishedRate;
    
    public static RInspectRecordCountRespVO defaultRInspectRecordCountRespVO() {
        RInspectRecordCountRespVO respVO = new RInspectRecordCountRespVO();
        respVO.setInspectCount(0L);
        respVO.setTotal(0L);
        respVO.setDayRingRate(BigDecimal.ZERO);
        respVO.setFinishedRate(BigDecimal.ZERO);
        respVO.setWeekRingRate(BigDecimal.ZERO);
        return respVO;
    }
}
