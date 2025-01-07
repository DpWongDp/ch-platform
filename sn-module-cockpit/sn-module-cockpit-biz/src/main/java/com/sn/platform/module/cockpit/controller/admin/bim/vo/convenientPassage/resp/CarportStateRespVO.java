package com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 停车场使用情况response VO
 * @date 2025/1/7
 */
@Data
@Builder
public class CarportStateRespVO {

    @Schema(description = "使用中车位数")
    private Integer using;

    @Schema(description = "空闲中车位数")
    private Integer idle;

    @Schema(description = "车位总数")
    private Integer total;

    public static CarportStateRespVO of(){
        return CarportStateRespVO.builder()
                .using(0)
                .idle(0)
                .total(0).build();
    }

}
