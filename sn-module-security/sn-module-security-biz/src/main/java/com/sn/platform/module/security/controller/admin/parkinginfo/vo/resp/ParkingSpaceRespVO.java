package com.sn.platform.module.security.controller.admin.parkinginfo.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 停车场车位信息统计Response VO类
 * @date 2024/11/13
 */
@Data
@Builder
@Schema(description = "停车场车位信息统计响应VO类")
public class ParkingSpaceRespVO {

    @Schema(description = "总数")
    private Integer total;

    @Schema(description = "空闲数")
    private Integer remain;

    @Schema(description = "已使用数")
    private Integer used;

    public static ParkingSpaceRespVO of(){
        return ParkingSpaceRespVO.builder()
                .total(0)
                .remain(0)
                .used(0).build();
    }

}
