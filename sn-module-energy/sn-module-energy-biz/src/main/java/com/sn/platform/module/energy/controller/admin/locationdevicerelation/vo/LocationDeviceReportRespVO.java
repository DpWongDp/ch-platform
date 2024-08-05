package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceReportRespVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

/**
 * @author laona
 * @since 2024-05-21
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LocationDeviceReportRespVO implements Serializable {
    
    private List<LocationDeviceReportDataRespVO> list;
    
    private BigDecimal total;
    
    private String statisticTime;
    
    private List<ProductDeviceReportRespVO.Dimension> lastYearTrend;
    
    public static LocationDeviceReportRespVO of() {
        LocationDeviceReportRespVO respVO = new LocationDeviceReportRespVO();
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
