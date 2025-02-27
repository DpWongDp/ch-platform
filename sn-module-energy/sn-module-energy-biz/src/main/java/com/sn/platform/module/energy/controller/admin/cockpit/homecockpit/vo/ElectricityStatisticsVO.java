package com.sn.platform.module.energy.controller.admin.cockpit.homecockpit.vo;

import com.sn.platform.framework.common.core.KeyValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 用电统计VO
 * @author LLD
 * @date 2024/12/27
 */
@Data
public class ElectricityStatisticsVO {

    @Schema(description = "本日用电/水量")
    private BigDecimal dayTotal;

    @Schema(description = "本月用电/水量")
    private BigDecimal monthTotal;

    @Schema(description = "本年用电/水量")
    private BigDecimal yearTotal;

    @Schema(description = "数据列表")
    private List<KeyValue<String, Object>> dataList;

    public static ElectricityStatisticsVO of() {
        return new ElectricityStatisticsVO();
    }

    public static ElectricityStatisticsVO ofDefault() {
        ElectricityStatisticsVO result = of();

        result.dayTotal = BigDecimal.ZERO;
        result.monthTotal = BigDecimal.ZERO;
        result.yearTotal = BigDecimal.ZERO;
        result.dataList = new ArrayList<>();

        return result;
    }
}
