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

    @Schema(description = "馆内-总数")
    private Integer inTotal;

    @Schema(description = "馆外-总数")
    private Integer outTotal;

    @Schema(description = "空闲数")
    private Integer remain;

    @Schema(description = "馆内-空闲数")
    private Integer inRemain;

    @Schema(description = "馆外-空闲数")
    private Integer outRemain;

    @Schema(description = "已使用数")
    private Integer used;

    @Schema(description = "馆内-已使用数")
    private Integer inUsed;

    @Schema(description = "馆外-已使用数")
    private Integer outUsed;

    public static ParkingSpaceRespVO of(){
        return ParkingSpaceRespVO.builder()
                .total(0)
                .inTotal(0)
                .outTotal(0)
                .remain(0)
                .inRemain(0)
                .outRemain(0)
                .used(0)
                .inUsed(0)
                .outUsed(0).build();
    }

}
