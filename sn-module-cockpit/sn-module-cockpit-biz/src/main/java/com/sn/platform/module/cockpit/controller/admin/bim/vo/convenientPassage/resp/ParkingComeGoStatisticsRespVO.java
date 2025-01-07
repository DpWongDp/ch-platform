package com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 车辆出入情况response VO类
 * @date 2025/1/7
 */
@Data
@Builder
public class ParkingComeGoStatisticsRespVO {

    @Schema(description = "访客出园车次")
    private Long visitorGo;

    @Schema(description = "内部人员出园车次")
    private Long insiderGo;

    @Schema(description = "总出园车次")
    private Long go;

    @Schema(description = "访客入园车次")
    private Long visitorCome;

    @Schema(description = "内部人员入园车次")
    private Long insiderCome;

    @Schema(description = "总入园车次")
    private Long come;

    @Schema(description = "总出入车次")
    private Long total;

    public static ParkingComeGoStatisticsRespVO of(){
        return ParkingComeGoStatisticsRespVO.builder()
                .visitorGo(0L)
                .insiderGo(0L)
                .go(0L)
                .visitorCome(0L)
                .insiderCome(0L)
                .come(0L)
                .total(0L).build();
    }

}
