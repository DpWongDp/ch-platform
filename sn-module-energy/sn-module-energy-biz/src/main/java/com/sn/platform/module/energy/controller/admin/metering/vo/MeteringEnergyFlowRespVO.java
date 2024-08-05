package com.sn.platform.module.energy.controller.admin.metering.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 能源流向  Resp VO
 *
 * @author 广西文船
 */
@Data
public class MeteringEnergyFlowRespVO {
    /**
     * 开始流向区域
     */
    private String headKeys;
    /**
     * 结束流向区域
     */
    private String tailKeys;
    /**
     * 流向值
     */
    private BigDecimal value;
}
