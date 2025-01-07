package com.sn.platform.module.security.api.parking.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 停车场车位信息统计DTO对象
 * @date 2025/1/7
 */
@Data
@Builder
public class ParkingSpaceRespDTO {

    @Schema(description = "总数")
    private Integer total;

    @Schema(description = "空闲数")
    private Integer remain;

    @Schema(description = "已使用数")
    private Integer used;

    public ParkingSpaceRespDTO of(){
        return ParkingSpaceRespDTO.builder()
                .total(0)
                .remain(0)
                .used(0).build();
    }
}
