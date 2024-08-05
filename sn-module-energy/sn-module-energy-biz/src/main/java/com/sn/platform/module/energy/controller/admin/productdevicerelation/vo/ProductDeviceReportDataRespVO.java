package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>设备用能数据列表</h1>
 * @author laona
 * @since 2024-05-21
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class ProductDeviceReportDataRespVO implements Serializable {
    
    /**
     * 设备
     */
    private String locationName;
    /**
     * 统计时间
     */
    private String statisticTime;
    /**
     * 当前读数
     */
    private BigDecimal currentTotal;
    /**
     * 用量
     */
    private BigDecimal value;
    /**
     * 费用
     */
    private BigDecimal cost;
    /**
     * 用量占比
     */
    private BigDecimal valueRate;
    /**
     * 费用占比
     */
    private BigDecimal costRate;
}
