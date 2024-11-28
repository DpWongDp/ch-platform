package com.sn.platform.module.cockpit.controller.admin.operational.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 运营驾驶舱(集团侧及园区侧)-租金回收TOP10响应对象
 * @date 2024/11/27
 */
@Data
@Builder
@Schema(description = "运营驾驶舱(集团侧)-租金回收TOP10响应对象")
public class OperationalRentTopRespVO {

    @Schema(description = "项目名称")
    private String itemName;

    @Schema(description = "租金回收率")
    private BigDecimal recoveryRate;

    public static OperationalRentTopRespVO of(String itemName){
        return OperationalRentTopRespVO.builder()
                .itemName(itemName)
                .recoveryRate(BigDecimal.ZERO).build();
    }

}
