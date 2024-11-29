package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧)-应收费用占比响应对象
 * @date 2024/11/28
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(集团侧)-应收费用占比响应对象")
public class OperationalGroupReceivableRatioRespVO {

    @Schema(description = "租金应收款(万元)")
    private BigDecimal rent;

    @Schema(description = "物业管理费应收款(万元)")
    private BigDecimal property;

    @Schema(description = "水费应收款(万元)")
    private BigDecimal water;

    @Schema(description = "电费应收款(万元)")
    private BigDecimal electricity;

    public static OperationalGroupReceivableRatioRespVO of(){
        return OperationalGroupReceivableRatioRespVO.builder()
                .rent(BigDecimal.ZERO)
                .property(BigDecimal.ZERO)
                .water(BigDecimal.ZERO)
                .electricity(BigDecimal.ZERO).build();
    }

}
