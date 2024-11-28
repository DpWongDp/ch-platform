package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(园区侧)-转化漏斗响应类
 * @date 2024/11/27
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(园区侧)-转化漏斗响应类")
public class OperationalParkFunnelRespVO {

    @Schema(description = "潜在客户数")
    private Integer latent;

    @Schema(description = "意向客户数")
    private Integer intention;

    @Schema(description = "协议数量")
    private Integer agreement;

    @Schema(description = "签约数量")
    private Integer sign;

    @Schema(description = "转化率(潜在客户->意向客户)")
    private BigDecimal latentRate;

    @Schema(description = "转化率(意向客户->协议数量)")
    private BigDecimal intentionRate;

    @Schema(description = "转化率(协议数量->签约数量)")
    private BigDecimal agreementRate;

    public static OperationalParkFunnelRespVO of(){
        return OperationalParkFunnelRespVO.builder()
                .latent(0)
                .intention(0)
                .agreement(0)
                .sign(0)
                .latentRate(BigDecimal.ZERO)
                .intentionRate(BigDecimal.ZERO)
                .agreementRate(BigDecimal.ZERO).build();
    }

}
