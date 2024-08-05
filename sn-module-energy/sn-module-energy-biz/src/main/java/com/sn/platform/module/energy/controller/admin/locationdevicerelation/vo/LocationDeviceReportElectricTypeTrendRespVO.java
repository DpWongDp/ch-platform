package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

/**
 * <h1>能源单价趋势响应 VO</h1>
 * @author laona
 * @since 2024-05-30
 */
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class LocationDeviceReportElectricTypeTrendRespVO implements Serializable {
    
    /**
     * 峰电
     */
    @Schema(description = "峰电")
    private List<DimensionVO> peakVoltage;
    /**
     * 谷电
     */
    @Schema(description = "谷电")
    private List<DimensionVO> valleyVoltage;
    /**
     * 平电
     */
    @Schema(description = "平电")
    private List<DimensionVO> flatVoltage;
    
    public static LocationDeviceReportElectricTypeTrendRespVO ofDefaultVO() {
        return LocationDeviceReportElectricTypeTrendRespVO.of(
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList()
        );
    }
    
    /**
     * 通过名称设置对应的数值
     * @param name 名称(峰电谷电平电)
     * @param supplier supplier
     * @return 当前对象
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportElectricTypeTrendRespVO compareAndSet(String name, Supplier<List<DimensionVO>> supplier) {
        switch (name) {
            case "峰电":
                setPeakVoltage(supplier.get());
                break;
            case "谷电":
                setValleyVoltage(supplier.get());
                break;
            case "平电":
                setFlatVoltage(supplier.get());
                break;
        }
        return this;
    }
}
