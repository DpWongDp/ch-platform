package com.sn.platform.module.maintenance.api.repairorder.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 工单完成率 response DTO
 * @date 2025/1/9
 */
@Data
@Builder
public class OrderCompletedRateRespDTO {

    @Schema(description = "标签")
    private String label;

    @Schema(description = "比率")
    private BigDecimal rate;

    public static BigDecimal getValue(OrderCompletedRateRespDTO dto) {
        return dto.getRate();
    }

}
