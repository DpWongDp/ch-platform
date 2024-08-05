package com.sn.platform.module.energy.controller.admin.productdevicerelation.vo;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

/**
 * <h1>设备用能数据列表</h1>
 * @author laona
 * @since 2024年5月22日
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDeviceReportRespVO implements Serializable {
    
    private List<ProductDeviceReportDataRespVO> list;
    
    private BigDecimal total;
    
    private String statisticTime;
    
    private List<Dimension> lastYearTrend;
    
    public static ProductDeviceReportRespVO of() {
        ProductDeviceReportRespVO respVO = new ProductDeviceReportRespVO();
        respVO.setList(Collections.emptyList());
        respVO.setStatisticTime(StrUtil.EMPTY);
        respVO.setTotal(BigDecimal.ZERO);
        return respVO;
    }
    
    @Data
    @AllArgsConstructor(staticName = "of")
    @NoArgsConstructor
    public static class Dimension {
        String key;
        BigDecimal val;
    }
}