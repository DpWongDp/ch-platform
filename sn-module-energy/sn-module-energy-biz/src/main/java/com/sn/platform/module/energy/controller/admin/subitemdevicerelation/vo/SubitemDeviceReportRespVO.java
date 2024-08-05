package com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <h1>分项用能报表数据 Resp VO</h1>
 * @author laona
 * @since 2024-05-31
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class SubitemDeviceReportRespVO implements Serializable {
    /**
     * 名称
     */
    private String name;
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
    private BigDecimal valueTotal;
    /**
     * 花费
     */
    private BigDecimal costTotal;
    /**
     * 用量占比
     */
    private BigDecimal valueRate;
    /**
     * 花费占比
     */
    private BigDecimal costRate;
    
    public SubitemDeviceReportRespVO ofDefaultVO() {
        return SubitemDeviceReportRespVO.of(
                StrUtil.EMPTY,
                StrUtil.EMPTY,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );
    }
    
    public static SubitemDeviceReportRespVO ofDefaultVO(String name) {
        return SubitemDeviceReportRespVO.of(
                name,
                StrUtil.EMPTY,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );
    }
}
