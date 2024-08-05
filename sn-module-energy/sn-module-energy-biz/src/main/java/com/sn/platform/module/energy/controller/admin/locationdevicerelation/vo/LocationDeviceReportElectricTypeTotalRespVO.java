package com.sn.platform.module.energy.controller.admin.locationdevicerelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * <h1>峰谷平分析-总量响应VO</h1>
 * @author laona
 * @since 2024-05-30
 */
@Schema(description = "峰谷平分析-总量响应VO")
@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "of")
public class LocationDeviceReportElectricTypeTotalRespVO implements Serializable {
    
    /**
     * 总值(峰谷平)
     */
    @Schema(description = "总值(峰谷平)")
    private ElectricTypeTotalVO total;
    /**
     * 峰电
     */
    @Schema(description = "峰电")
    private ElectricTypeTotalVO peakVoltage;
    /**
     * 谷电
     */
    @Schema(description = "谷电")
    private ElectricTypeTotalVO valleyVoltage;
    /**
     * 平电
     */
    @Schema(description = "平电")
    private ElectricTypeTotalVO flatVoltage;
    
    
    public static LocationDeviceReportElectricTypeTotalRespVO ofDefaultVO() {
        return LocationDeviceReportElectricTypeTotalRespVO.of(
                ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO(),
                ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO(),
                ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO(),
                ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO()
        );
    }
    
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor(staticName = "of")
    public static class ElectricTypeTotalVO implements Serializable {
        /**
         * 总用量
         */
        @Schema(description = "总用量")
        private BigDecimal totalValue;
        /**
         * 总花费
         */
        @Schema(description = "总花费")
        private BigDecimal totalCost;
        
        public static ElectricTypeTotalVO ofDefaultElectricTypeTotalVO() {
            return ElectricTypeTotalVO.of(BigDecimal.ZERO, BigDecimal.ZERO);
        }
    }
    
    /**
     * 通过名称设置对应的数值
     * @param name 名称(峰电谷电平电)
     * @param supplier supplier
     * @return 当前对象
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportElectricTypeTotalRespVO compareAndSet(String name, Supplier<ElectricTypeTotalVO> supplier) {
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
    
    /**
     * 通过统计数据计算总量
     */
    @SuppressWarnings("Duplicates")
    public LocationDeviceReportElectricTypeTotalRespVO calculateTotal() {
        ElectricTypeTotalVO totalVO = ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO();
        totalVO.setTotalCost(
                Optional.ofNullable(getPeakVoltage())
                        .orElse(ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO())
                        .getTotalCost()
                        .add(
                                Optional.ofNullable(getFlatVoltage())
                                        .orElse(ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO())
                                        .getTotalCost()
                        )
                        .add(
                                Optional.ofNullable(getValleyVoltage())
                                        .orElse(ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO())
                                        .getTotalCost()
                        )
        );
        totalVO.setTotalValue(
                Optional.ofNullable(getPeakVoltage())
                        .orElse(ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO())
                        .getTotalValue()
                        .add(
                                Optional.ofNullable(getFlatVoltage())
                                        .orElse(ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO())
                                        .getTotalValue()
                        )
                        .add(
                                Optional.ofNullable(getValleyVoltage())
                                        .orElse(ElectricTypeTotalVO.ofDefaultElectricTypeTotalVO())
                                        .getTotalValue()
                        )
        );
        this.setTotal(totalVO);
        return this;
    }
}
