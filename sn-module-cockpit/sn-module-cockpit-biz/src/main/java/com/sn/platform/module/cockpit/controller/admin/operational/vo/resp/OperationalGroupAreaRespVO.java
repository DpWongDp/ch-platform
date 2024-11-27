package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧)-招商分析响应对象
 * @date 2024/11/26
 */
@Data
@Schema(description = "运营驾驶舱(集团侧)-招商分析响应对象")
public class OperationalGroupAreaRespVO {

    @Schema(description = "各业态出租信息")
    private List<AreaData> data;

    @Data
    @Builder
    public static class AreaData{

        @Schema(description = "业态名称")
        private String areaName;

        @Schema(description = "总面积")
        private BigDecimal totalArea;

        @Schema(description = "已出租面积")
        private BigDecimal leasedArea;

        @Schema(description = "空置面积")
        private BigDecimal vacantArea;

    }

    public static AreaData getData(String areaName){
        return AreaData.builder()
                .areaName(areaName)
                .totalArea(BigDecimal.ZERO)
                .leasedArea(BigDecimal.ZERO)
                .vacantArea(BigDecimal.ZERO).build();
    }
}
