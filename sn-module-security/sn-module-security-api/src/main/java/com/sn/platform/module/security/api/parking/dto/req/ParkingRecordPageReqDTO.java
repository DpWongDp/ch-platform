package com.sn.platform.module.security.api.parking.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 车辆通行记录分页request DTO
 * @date 2025/1/7
 */
@Data
@Builder
public class ParkingRecordPageReqDTO {

    @Schema(description = "当前页码")
    private Integer pageNo;

    @Schema(description = "本页记录条数")
    private Integer pageSize;

    @Schema(description = "车牌号")
    private String carNumber;

    @Schema(description = "车辆类型(0:月保车辆;1:临时车辆)")
    private Integer carType;

    @Schema(description = "通道号")
    private String channelNumber;

}
