package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧)-运营总览响应对象
 * @date 2024/11/27
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(集团侧)-运营总览响应对象")
public class OperationalParkOverviewRespVO {

    @Schema(description = "分项详细信息")
    private List<ItemData> data;

    @Data
    @Builder
    public static class ItemData{

        @Schema(description = "分项名称")
        private String itemName;

        @Schema(description = "应收租金")
        private BigDecimal receivable;

        @Schema(description = "实收租金")
        private BigDecimal received;

        @Schema(description = "租金回收率")
        private BigDecimal recoveryRate;

    }

    public static ItemData getData(String itemName){
        return ItemData.builder()
                .itemName(itemName)
                .receivable(BigDecimal.ZERO)
                .received(BigDecimal.ZERO)
                .recoveryRate(BigDecimal.ZERO).build();
    }

    public static OperationalParkOverviewRespVO of(List<ItemData> data){
        return OperationalParkOverviewRespVO.builder()
                .data(data).build();
    }
}
