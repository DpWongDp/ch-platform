package com.sn.platform.module.emergency.controller.admin.drilllogs.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DrillLogsCountByYearVo implements Serializable {
    private static final long serialVersionUID = -3918338637233545607L;

    /**
     * 维度
     */
    private String dimension;
    /**
     * 数值
     */
    private BigDecimal value;
}
