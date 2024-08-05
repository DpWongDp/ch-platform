package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * <h1>区域用能趋势</h1>
 * @author laona
 * @since 2024-05-27
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class LocationDeviceReportTrendRespVO implements Serializable {
    
    /**
     * 用量
     */
    List<DimensionVO> usageList;
    
    /**
     * 花费
     */
    List<DimensionVO> costList;
    
}
