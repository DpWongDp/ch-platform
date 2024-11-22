package com.sn.platform.module.cockpit.controller.admin.integrative.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 综合驾驶舱(集团侧)-集团概况 Response VO
 * @date 2024/11/21
 */
@Data
@Builder
@Schema(description = "综合驾驶舱-集团概况响应类")
public class IntegrativeGroupOverviewRespVO {

    @Schema(description = "运营园区数")
    private Integer operatingPark;

    @Schema(description = "在园企业数")
    private Integer enterprise;

    @Schema(description = "占地面积")
    private BigDecimal totalArea;

    @Schema(description = "建筑面积")
    private BigDecimal floorArea;

    @Schema(description = "创新型中小企业数")
    private Integer innovation;

    @Schema(description = "专精特新小巨人企业数")
    private Integer specialized;

    @Schema(description = "可租售面积")
    private BigDecimal rentableArea;

    @Schema(description = "出租率")
    private BigDecimal occupancyRate;

    public static IntegrativeGroupOverviewRespVO of(){
        return IntegrativeGroupOverviewRespVO.builder()
                .operatingPark(0)
                .enterprise(0)
                .totalArea(BigDecimal.ZERO)
                .floorArea(BigDecimal.ZERO)
                .innovation(0)
                .specialized(0)
                .rentableArea(BigDecimal.ZERO)
                .occupancyRate(BigDecimal.ZERO).build();
    }

}
